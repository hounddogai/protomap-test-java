package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationSlotCodeLengthRule rule = new ReconciliationSlotCodeLengthRule(32);
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
