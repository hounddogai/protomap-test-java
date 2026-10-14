package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRequestBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PoolRequestBatchSizeRangeRule rule = new PoolRequestBatchSizeRangeRule(1000, 3600);
        PoolRequest item = PoolRequests.newPoolRequest("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
