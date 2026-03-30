package ma.fstg.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthDemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void accessHomeRedirectsWhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/home"))
               .andExpect(status().is3xxRedirection())
               .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    @WithMockUser(username = "member", roles = {"USER"})
    void memberCanAccessMemberSpace() throws Exception {
        mockMvc.perform(get("/member/space"))
               .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "member", roles = {"USER"})
    void memberCannotAccessAdminPanel() throws Exception {
        mockMvc.perform(get("/admin/panel"))
               .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "manager", roles = {"ADMIN"})
    void managerCanAccessAdminPanel() throws Exception {
        mockMvc.perform(get("/admin/panel"))
               .andExpect(status().isOk());
    }
}
