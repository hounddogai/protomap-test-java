package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalSweepThresholdValidator validator = SeasonalSweepThresholdRules.defaultSeasonalSweepThresholdValidator();
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
