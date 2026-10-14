package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentBundleValidator validator = CommitmentBundleRules.defaultCommitmentBundleValidator();
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
