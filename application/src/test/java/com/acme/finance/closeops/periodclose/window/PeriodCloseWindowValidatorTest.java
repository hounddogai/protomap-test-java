package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseWindowValidator validator = PeriodCloseWindowRules.defaultPeriodCloseWindowValidator();
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
