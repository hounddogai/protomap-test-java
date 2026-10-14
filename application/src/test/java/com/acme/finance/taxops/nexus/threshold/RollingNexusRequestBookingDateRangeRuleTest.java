package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusRequestBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        RollingNexusRequestBookingDateRangeRule rule = new RollingNexusRequestBookingDateRangeRule(32, 80);
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("x", "y");
        item.setBookingDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
