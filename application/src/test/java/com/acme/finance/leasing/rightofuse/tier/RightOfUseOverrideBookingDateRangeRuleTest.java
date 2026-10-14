package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseOverrideBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        RightOfUseOverrideBookingDateRangeRule rule = new RightOfUseOverrideBookingDateRangeRule(120, 1000);
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
