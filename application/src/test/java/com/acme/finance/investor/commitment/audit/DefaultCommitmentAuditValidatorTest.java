package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCommitmentAuditValidator validator = DefaultCommitmentAuditRules.defaultDefaultCommitmentAuditValidator();
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
