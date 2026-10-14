package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSegmentCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DeferralSegmentCreatedAtRangeRule rule = new DeferralSegmentCreatedAtRangeRule(64, 120);
        DeferralSegment item = DeferralSegments.newDeferralSegment("x", "y");
        item.setCreatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
