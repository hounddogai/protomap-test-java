package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationWindowMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        GlobalAllocationWindowMaximumRangeRule rule = new GlobalAllocationWindowMaximumRangeRule(1.8, 461.3);
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("x", "y");
        item.setMaximum(462.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
