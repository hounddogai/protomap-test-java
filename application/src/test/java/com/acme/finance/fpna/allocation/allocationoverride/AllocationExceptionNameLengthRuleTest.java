package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationExceptionNameLengthRule rule = new AllocationExceptionNameLengthRule(3600);
        AllocationException item = AllocationExceptions.newAllocationException("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
