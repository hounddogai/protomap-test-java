package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationTierCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        ReconciliationTierCounterpartyLengthRule rule = new ReconciliationTierCounterpartyLengthRule(16);
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("x", "y");
        item.setCounterparty("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
