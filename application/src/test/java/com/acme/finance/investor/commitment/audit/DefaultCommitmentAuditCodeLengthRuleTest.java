package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultCommitmentAuditCodeLengthRule rule = new DefaultCommitmentAuditCodeLengthRule(3600);
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
