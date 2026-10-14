package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AdaptivePoolSlotScoreRangeRule rule = new AdaptivePoolSlotScoreRangeRule(6.8, 3537.5);
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("x", "y");
        item.setScore(3539.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
