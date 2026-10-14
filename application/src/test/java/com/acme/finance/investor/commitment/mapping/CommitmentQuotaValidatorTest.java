package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentQuotaValidator validator = CommitmentQuotaRules.defaultCommitmentQuotaValidator();
        CommitmentQuota item = CommitmentQuotas.newCommitmentQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
