package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolSnapshotPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PoolSnapshotPhoneLengthRule rule = new PoolSnapshotPhoneLengthRule(120);
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
