package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        DefaultCommitmentAuditCurrencyLengthRule rule = new DefaultCommitmentAuditCurrencyLengthRule(1000);
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
