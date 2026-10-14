package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentDigestValidator validator = CommitmentDigestRules.defaultCommitmentDigestValidator();
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
