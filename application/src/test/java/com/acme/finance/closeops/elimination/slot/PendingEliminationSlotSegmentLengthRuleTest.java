package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingEliminationSlotSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        PendingEliminationSlotSegmentLengthRule rule = new PendingEliminationSlotSegmentLengthRule(32);
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("x", "y");
        item.setSegment("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
