package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSnapshotQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PoolSnapshotQuantityRangeRule rule = new PoolSnapshotQuantityRangeRule(16, 3600);
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
