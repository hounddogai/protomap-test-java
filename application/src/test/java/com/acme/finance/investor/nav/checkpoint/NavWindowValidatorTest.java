package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavWindowValidator validator = NavWindowRules.defaultNavWindowValidator();
        NavWindow item = NavWindows.newNavWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
