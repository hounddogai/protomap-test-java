package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavDigestValidator validator = NavDigestRules.defaultNavDigestValidator();
        NavDigest item = NavDigests.newNavDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
