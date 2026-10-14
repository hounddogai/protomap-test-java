package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSlotRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ReconciliationSlotRequiredContactEmailRule rule = new ReconciliationSlotRequiredContactEmailRule("reconciliation slot needs this field");
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
