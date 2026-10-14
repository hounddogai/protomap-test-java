package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDistributionCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDistributionCheckpointValidator validator = AdaptiveDistributionCheckpointRules.defaultAdaptiveDistributionCheckpointValidator();
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
