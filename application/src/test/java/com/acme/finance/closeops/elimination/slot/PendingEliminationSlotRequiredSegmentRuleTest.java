package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingEliminationSlotRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        PendingEliminationSlotRequiredSegmentRule rule = new PendingEliminationSlotRequiredSegmentRule("pending elimination slot needs a value");
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
