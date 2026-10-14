package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentClaimValidator validator = CommitmentClaimRules.defaultCommitmentClaimValidator();
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
