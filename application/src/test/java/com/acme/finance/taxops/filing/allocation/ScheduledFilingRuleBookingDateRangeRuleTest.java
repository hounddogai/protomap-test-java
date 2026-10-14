package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingRuleBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ScheduledFilingRuleBookingDateRangeRule rule = new ScheduledFilingRuleBookingDateRangeRule(32, 80);
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("x", "y");
        item.setBookingDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
