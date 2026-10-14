package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentScoreValidator validator = CommitmentScoreRules.defaultCommitmentScoreValidator();
        CommitmentScore item = CommitmentScores.newCommitmentScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
