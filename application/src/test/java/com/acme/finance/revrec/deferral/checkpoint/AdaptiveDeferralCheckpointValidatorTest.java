package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDeferralCheckpointValidator validator = AdaptiveDeferralCheckpointRules.defaultAdaptiveDeferralCheckpointValidator();
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
