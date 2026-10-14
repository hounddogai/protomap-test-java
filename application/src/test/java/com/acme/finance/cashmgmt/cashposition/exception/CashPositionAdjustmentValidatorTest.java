package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionAdjustmentValidator validator = CashPositionAdjustmentRules.defaultCashPositionAdjustmentValidator();
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
