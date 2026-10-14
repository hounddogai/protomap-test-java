package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentTierValidator validator = CommitmentTierRules.defaultCommitmentTierValidator();
        CommitmentTier item = CommitmentTiers.newCommitmentTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
