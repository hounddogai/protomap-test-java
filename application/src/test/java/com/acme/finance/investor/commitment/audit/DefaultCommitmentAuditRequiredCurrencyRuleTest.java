package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DefaultCommitmentAuditRequiredCurrencyRule rule = new DefaultCommitmentAuditRequiredCurrencyRule("default commitment audit needs an entry");
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
