package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReconciliationTierRequiredCodeRule rule = new ReconciliationTierRequiredCodeRule("reconciliation tier needs an entry");
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
