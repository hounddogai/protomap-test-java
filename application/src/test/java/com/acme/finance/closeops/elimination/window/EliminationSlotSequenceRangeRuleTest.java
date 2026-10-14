package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationSlotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        EliminationSlotSequenceRangeRule rule = new EliminationSlotSequenceRangeRule(32, 32);
        EliminationSlot item = EliminationSlots.newEliminationSlot("x", "y");
        item.setSequence(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
