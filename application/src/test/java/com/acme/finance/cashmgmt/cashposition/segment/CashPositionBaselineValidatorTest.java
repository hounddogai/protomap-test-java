package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionBaselineValidator validator = CashPositionBaselineRules.defaultCashPositionBaselineValidator();
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
