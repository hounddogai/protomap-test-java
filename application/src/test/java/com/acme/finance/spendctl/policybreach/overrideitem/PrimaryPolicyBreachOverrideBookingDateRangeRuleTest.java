package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryPolicyBreachOverrideBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        PrimaryPolicyBreachOverrideBookingDateRangeRule rule = new PrimaryPolicyBreachOverrideBookingDateRangeRule(32, 3600);
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
