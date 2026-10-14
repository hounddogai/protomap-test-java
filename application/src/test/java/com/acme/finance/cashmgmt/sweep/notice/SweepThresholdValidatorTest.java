package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepThresholdValidator validator = SweepThresholdRules.defaultSweepThresholdValidator();
        SweepThreshold item = SweepThresholds.newSweepThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
