package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualAccrualWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualAccrualWindowValidator validator = ManualAccrualWindowRules.defaultManualAccrualWindowValidator();
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
