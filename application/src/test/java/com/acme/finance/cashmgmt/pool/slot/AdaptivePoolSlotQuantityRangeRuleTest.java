package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AdaptivePoolSlotQuantityRangeRule rule = new AdaptivePoolSlotQuantityRangeRule(80, 3600);
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
