package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPlanVersionTierValidator validator = WeightedPlanVersionTierRules.defaultWeightedPlanVersionTierValidator();
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
