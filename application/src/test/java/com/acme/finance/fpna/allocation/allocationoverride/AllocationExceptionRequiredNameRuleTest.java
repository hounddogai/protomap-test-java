package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationExceptionRequiredNameRule rule = new AllocationExceptionRequiredNameRule("allocation exception needs this field");
        AllocationException item = AllocationExceptions.newAllocationException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
