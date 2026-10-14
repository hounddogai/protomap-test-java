package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolSnapshotCodeLengthRule rule = new PoolSnapshotCodeLengthRule(120);
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
