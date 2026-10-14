package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationBatchRequiredCodeRule rule = new AllocationBatchRequiredCodeRule("allocation batch needs an entry");
        AllocationBatch item = AllocationBatches.newAllocationBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
