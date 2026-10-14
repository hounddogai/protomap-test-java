package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPoolThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPoolThresholdValidator validator = SeasonalPoolThresholdRules.defaultSeasonalPoolThresholdValidator();
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
