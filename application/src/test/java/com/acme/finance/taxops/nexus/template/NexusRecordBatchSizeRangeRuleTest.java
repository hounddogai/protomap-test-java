package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusRecordBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NexusRecordBatchSizeRangeRule rule = new NexusRecordBatchSizeRangeRule(16, 120);
        NexusRecord item = NexusRecords.newNexusRecord("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
