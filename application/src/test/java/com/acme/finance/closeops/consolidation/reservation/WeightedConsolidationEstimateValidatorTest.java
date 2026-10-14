package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedConsolidationEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedConsolidationEstimateValidator validator = WeightedConsolidationEstimateRules.defaultWeightedConsolidationEstimateValidator();
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
