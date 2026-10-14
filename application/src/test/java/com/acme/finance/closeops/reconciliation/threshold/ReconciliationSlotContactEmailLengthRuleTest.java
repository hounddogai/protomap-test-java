package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSlotContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        ReconciliationSlotContactEmailLengthRule rule = new ReconciliationSlotContactEmailLengthRule(80);
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("x", "y");
        item.setContactEmail("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
