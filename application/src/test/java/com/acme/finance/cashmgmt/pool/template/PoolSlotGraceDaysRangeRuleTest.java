package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSlotGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PoolSlotGraceDaysRangeRule rule = new PoolSlotGraceDaysRangeRule(32, 86400);
        PoolSlot item = PoolSlots.newPoolSlot("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
