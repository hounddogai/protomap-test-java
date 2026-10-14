package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingEliminationSlotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingEliminationSlotLabelLengthRule rule = new PendingEliminationSlotLabelLengthRule(80);
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
