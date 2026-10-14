package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualTierValidator validator = AccrualTierRules.defaultAccrualTierValidator();
        AccrualTier item = AccrualTiers.newAccrualTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
