package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        BatchedTaxLotAllocationCreatedAtRangeRule rule = new BatchedTaxLotAllocationCreatedAtRangeRule(16, 80);
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("x", "y");
        item.setCreatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
