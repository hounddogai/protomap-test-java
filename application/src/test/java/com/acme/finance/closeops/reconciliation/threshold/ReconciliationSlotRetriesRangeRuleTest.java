package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSlotRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ReconciliationSlotRetriesRangeRule rule = new ReconciliationSlotRetriesRangeRule(3600, 86400);
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
