package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        BatchedTaxLotAllocationCeilingRangeRule rule = new BatchedTaxLotAllocationCeilingRangeRule(9.2, 389.0);
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("x", "y");
        item.setCeiling(390.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
