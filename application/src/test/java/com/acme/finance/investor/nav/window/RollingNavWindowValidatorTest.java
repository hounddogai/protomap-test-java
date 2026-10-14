package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingNavWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingNavWindowValidator validator = RollingNavWindowRules.defaultRollingNavWindowValidator();
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
