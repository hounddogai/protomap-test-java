package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAllocationThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CapitalCallAllocationThresholdRangeRule rule = new CapitalCallAllocationThresholdRangeRule(7.8, 2518.8);
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("x", "y");
        item.setThreshold(2520.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
