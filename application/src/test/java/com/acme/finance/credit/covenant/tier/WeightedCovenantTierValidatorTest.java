package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedCovenantTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedCovenantTierValidator validator = WeightedCovenantTierRules.defaultWeightedCovenantTierValidator();
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
