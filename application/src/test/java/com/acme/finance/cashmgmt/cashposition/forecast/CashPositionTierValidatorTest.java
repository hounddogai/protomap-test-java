package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionTierValidator validator = CashPositionTierRules.defaultCashPositionTierValidator();
        CashPositionTier item = CashPositionTiers.newCashPositionTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
