package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolSlotOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PoolSlotOwnerIdLengthRule rule = new PoolSlotOwnerIdLengthRule(86400);
        PoolSlot item = PoolSlots.newPoolSlot("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
