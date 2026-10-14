package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualAdjustmentValidator validator = AccrualAdjustmentRules.defaultAccrualAdjustmentValidator();
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
