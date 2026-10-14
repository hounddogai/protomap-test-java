package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUsePolicyBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        RightOfUsePolicyBookingDateRangeRule rule = new RightOfUsePolicyBookingDateRangeRule(16, 1000);
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
