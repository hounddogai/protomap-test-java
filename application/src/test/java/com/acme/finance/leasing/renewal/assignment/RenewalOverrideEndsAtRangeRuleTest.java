package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalOverrideEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        RenewalOverrideEndsAtRangeRule rule = new RenewalOverrideEndsAtRangeRule(64, 3600);
        RenewalOverride item = RenewalOverrides.newRenewalOverride("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
