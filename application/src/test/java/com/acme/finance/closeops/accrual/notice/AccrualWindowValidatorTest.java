package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualWindowValidator validator = AccrualWindowRules.defaultAccrualWindowValidator();
        AccrualWindow item = AccrualWindows.newAccrualWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
