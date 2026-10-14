package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationExceptionTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AllocationExceptionTenorDaysRangeRule rule = new AllocationExceptionTenorDaysRangeRule(64, 3600);
        AllocationException item = AllocationExceptions.newAllocationException("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
