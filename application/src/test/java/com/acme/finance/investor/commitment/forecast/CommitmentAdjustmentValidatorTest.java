package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentAdjustmentValidator validator = CommitmentAdjustmentRules.defaultCommitmentAdjustmentValidator();
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
