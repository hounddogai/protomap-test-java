package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        BatchedTaxLotAllocationGlAccountLengthRule rule = new BatchedTaxLotAllocationGlAccountLengthRule(32);
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("x", "y");
        item.setGlAccount("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
