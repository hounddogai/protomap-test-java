package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationSlotRequiredCodeRule rule = new EliminationSlotRequiredCodeRule("elimination slot needs an entry");
        EliminationSlot item = EliminationSlots.newEliminationSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
