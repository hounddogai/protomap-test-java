package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBatchCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        AllocationBatchCountryLengthRule rule = new AllocationBatchCountryLengthRule(255);
        AllocationBatch item = AllocationBatches.newAllocationBatch("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
