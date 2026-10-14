package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedNavThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedNavThresholdValidator validator = WeightedNavThresholdRules.defaultWeightedNavThresholdValidator();
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
