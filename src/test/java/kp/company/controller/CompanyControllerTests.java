package kp.company.controller;

import kp.company.controller.base.TestsBase;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.lang.invoke.MethodHandles;

/**
 * Application tests for a company with server-side support.
 */
@WebMvcTest(CompanyController.class)
class CompanyControllerTests extends TestsBase {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    /**
     * Tests forwarding from the root URL to the index page.
     *
     * @throws Exception if an error occurs during the test
     */
    @Test
    @DisplayName("🟩 should forward from root to index page")
    void shouldForwardFromRootToIndexPage() throws Exception {
        // GIVEN
        final MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders
                .get("/");
        // WHEN
        final ResultActions resultActions = mockMvc.perform(requestBuilder);
        // THEN
        resultActions.andExpect(MockMvcResultMatchers.status().isOk());
        resultActions.andExpect(MockMvcResultMatchers.forwardedUrl("index.html"));
        logger.info("shouldForwardFromRootToIndexPage():");
    }

    /**
     * Tests retrieving the company home page.
     *
     * @throws Exception if an error occurs during the test
     */
    @Test
    @DisplayName("🟩 should get home page")
    void shouldGetHomePage() throws Exception {
        // GIVEN
        final MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders
                .get("/company");
        // WHEN
        final ResultActions resultActions = mockMvc.perform(requestBuilder);
        // THEN
        resultActions.andExpect(MockMvcResultMatchers.status().isOk());
        resultActions.andExpect(
                MockMvcResultMatchers.content().string(Matchers.containsString(accessor.getMessage("company"))));
        resultActions.andExpect(
                MockMvcResultMatchers.content().string(Matchers.containsString(accessor.getMessage("departments"))));
        logger.info("shouldGetHomePage():");
    }
}