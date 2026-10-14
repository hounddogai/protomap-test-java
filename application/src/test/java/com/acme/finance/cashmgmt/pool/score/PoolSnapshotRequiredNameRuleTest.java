package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PoolSnapshotRequiredNameRule rule = new PoolSnapshotRequiredNameRule("pool snapshot needs a value");
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
