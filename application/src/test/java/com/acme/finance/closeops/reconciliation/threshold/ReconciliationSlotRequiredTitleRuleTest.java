package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReconciliationSlotRequiredTitleRule rule = new ReconciliationSlotRequiredTitleRule("reconciliation slot needs this field");
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
