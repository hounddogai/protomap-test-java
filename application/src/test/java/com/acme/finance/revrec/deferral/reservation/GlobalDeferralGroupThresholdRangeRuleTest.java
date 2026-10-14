package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDeferralGroupThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        GlobalDeferralGroupThresholdRangeRule rule = new GlobalDeferralGroupThresholdRangeRule(3.0, 2607.9);
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("x", "y");
        item.setThreshold(2609.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
