package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSlotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        PoolSlotRateRangeRule rule = new PoolSlotRateRangeRule(0.0, 1435.5);
        PoolSlot item = PoolSlots.newPoolSlot("x", "y");
        item.setRate(1437.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
