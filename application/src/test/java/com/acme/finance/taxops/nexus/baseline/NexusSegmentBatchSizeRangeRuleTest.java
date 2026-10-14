package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSegmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NexusSegmentBatchSizeRangeRule rule = new NexusSegmentBatchSizeRangeRule(32, 1000);
        NexusSegment item = NexusSegments.newNexusSegment("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
