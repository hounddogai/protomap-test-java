package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepRuleBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        SweepRuleBookingDateRangeRule rule = new SweepRuleBookingDateRangeRule(120, 255);
        SweepRule item = SweepRules.newSweepRule("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
