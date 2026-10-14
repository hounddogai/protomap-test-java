package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverRecordBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        GlobalDriverRecordBatchSizeRangeRule rule = new GlobalDriverRecordBatchSizeRangeRule(255, 86400);
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
