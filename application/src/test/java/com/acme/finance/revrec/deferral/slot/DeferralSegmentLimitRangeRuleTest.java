package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSegmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DeferralSegmentLimitRangeRule rule = new DeferralSegmentLimitRangeRule(64, 80);
        DeferralSegment item = DeferralSegments.newDeferralSegment("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
