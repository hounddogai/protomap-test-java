package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationTierRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ReconciliationTierRequiredCounterpartyRule rule = new ReconciliationTierRequiredCounterpartyRule("reconciliation tier needs an entry");
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
