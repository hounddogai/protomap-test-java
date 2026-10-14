package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        GlobalLeaseMilestoneTenorDaysRangeRule rule = new GlobalLeaseMilestoneTenorDaysRangeRule(120, 3600);
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
