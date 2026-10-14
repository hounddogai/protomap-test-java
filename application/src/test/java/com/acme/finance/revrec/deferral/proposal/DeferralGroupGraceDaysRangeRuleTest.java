package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralGroupGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        DeferralGroupGraceDaysRangeRule rule = new DeferralGroupGraceDaysRangeRule(80, 255);
        DeferralGroup item = DeferralGroups.newDeferralGroup("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
