package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAllocationLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        CapitalCallAllocationLimitRangeRule rule = new CapitalCallAllocationLimitRangeRule(64, 3600);
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
