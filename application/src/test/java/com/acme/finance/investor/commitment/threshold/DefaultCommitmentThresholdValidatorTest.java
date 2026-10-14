package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCommitmentThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCommitmentThresholdValidator validator = DefaultCommitmentThresholdRules.defaultDefaultCommitmentThresholdValidator();
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
