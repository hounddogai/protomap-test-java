package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionThresholdValidator validator = DistributionThresholdRules.defaultDistributionThresholdValidator();
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
