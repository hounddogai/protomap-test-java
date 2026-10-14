package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolSnapshotChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        PoolSnapshotChecksumLengthRule rule = new PoolSnapshotChecksumLengthRule(32);
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
