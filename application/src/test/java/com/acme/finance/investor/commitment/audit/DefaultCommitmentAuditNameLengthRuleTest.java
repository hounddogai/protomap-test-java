package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DefaultCommitmentAuditNameLengthRule rule = new DefaultCommitmentAuditNameLengthRule(16);
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
