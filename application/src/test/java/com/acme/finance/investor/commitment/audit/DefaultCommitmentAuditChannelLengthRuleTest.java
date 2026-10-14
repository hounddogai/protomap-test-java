package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        DefaultCommitmentAuditChannelLengthRule rule = new DefaultCommitmentAuditChannelLengthRule(3600);
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
