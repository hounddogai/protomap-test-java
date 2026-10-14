package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSlotEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PoolSlotEndsAtRangeRule rule = new PoolSlotEndsAtRangeRule(3600, 86400);
        PoolSlot item = PoolSlots.newPoolSlot("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
