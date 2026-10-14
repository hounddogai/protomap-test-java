package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReconciliationTierNameLengthRule rule = new ReconciliationTierNameLengthRule(80);
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
