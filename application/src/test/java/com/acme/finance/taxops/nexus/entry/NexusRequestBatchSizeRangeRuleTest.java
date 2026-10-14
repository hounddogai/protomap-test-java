package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusRequestBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NexusRequestBatchSizeRangeRule rule = new NexusRequestBatchSizeRangeRule(120, 255);
        NexusRequest item = NexusRequests.newNexusRequest("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
