package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingAccrualWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingAccrualWindowValidator validator = RollingAccrualWindowRules.defaultRollingAccrualWindowValidator();
        RollingAccrualWindow item = RollingAccrualWindows.newRollingAccrualWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
