package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingEliminationSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingEliminationSlotRequiredCodeRule rule = new PendingEliminationSlotRequiredCodeRule("pending elimination slot needs an entry");
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
