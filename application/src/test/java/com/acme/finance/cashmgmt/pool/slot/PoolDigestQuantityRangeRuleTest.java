package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolDigestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PoolDigestQuantityRangeRule rule = new PoolDigestQuantityRangeRule(64, 64);
        PoolDigest item = PoolDigests.newPoolDigest("x", "y");
        item.setQuantity(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
