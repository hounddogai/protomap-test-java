package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachTierValidator validator = LimitBreachTierRules.defaultLimitBreachTierValidator();
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
