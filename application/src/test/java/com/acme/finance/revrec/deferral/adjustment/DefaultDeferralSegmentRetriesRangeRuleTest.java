package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DefaultDeferralSegmentRetriesRangeRule rule = new DefaultDeferralSegmentRetriesRangeRule(80, 86400);
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
