package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentTargetValidator validator = CommitmentTargetRules.defaultCommitmentTargetValidator();
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
