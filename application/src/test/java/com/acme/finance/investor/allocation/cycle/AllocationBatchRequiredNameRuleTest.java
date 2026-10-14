package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationBatchRequiredNameRule rule = new AllocationBatchRequiredNameRule("allocation batch needs this field");
        AllocationBatch item = AllocationBatches.newAllocationBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
