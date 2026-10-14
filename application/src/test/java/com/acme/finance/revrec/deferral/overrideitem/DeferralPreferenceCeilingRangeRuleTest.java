package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralPreferenceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        DeferralPreferenceCeilingRangeRule rule = new DeferralPreferenceCeilingRangeRule(0.4, 4627.9);
        DeferralPreference item = DeferralPreferences.newDeferralPreference("x", "y");
        item.setCeiling(4629.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
