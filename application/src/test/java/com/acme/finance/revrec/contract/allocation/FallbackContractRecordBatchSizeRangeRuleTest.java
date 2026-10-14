package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractRecordBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FallbackContractRecordBatchSizeRangeRule rule = new FallbackContractRecordBatchSizeRangeRule(80, 3600);
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
