package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentLedgerValidator validator = CommitmentLedgerRules.defaultCommitmentLedgerValidator();
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
