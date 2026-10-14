package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ScheduledNavAdjustmentTenorDaysRangeRule rule = new ScheduledNavAdjustmentTenorDaysRangeRule(16, 255);
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
