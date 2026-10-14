package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolSlotRequiredCodeRule rule = new PoolSlotRequiredCodeRule("pool slot needs an entry");
        PoolSlot item = PoolSlots.newPoolSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
