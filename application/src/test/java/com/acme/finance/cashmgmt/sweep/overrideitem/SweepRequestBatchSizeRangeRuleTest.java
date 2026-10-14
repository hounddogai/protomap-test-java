package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepRequestBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        SweepRequestBatchSizeRangeRule rule = new SweepRequestBatchSizeRangeRule(64, 3600);
        SweepRequest item = SweepRequests.newSweepRequest("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
