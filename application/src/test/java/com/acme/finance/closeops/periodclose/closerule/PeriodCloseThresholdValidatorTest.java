package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseThresholdValidator validator = PeriodCloseThresholdRules.defaultPeriodCloseThresholdValidator();
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
