package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        EliminationSlotRequiredTitleRule rule = new EliminationSlotRequiredTitleRule("elimination slot needs a value");
        EliminationSlot item = EliminationSlots.newEliminationSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
