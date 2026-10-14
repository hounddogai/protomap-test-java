package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        DefaultDeferralSegmentQuantityRangeRule rule = new DefaultDeferralSegmentQuantityRangeRule(32, 120);
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
