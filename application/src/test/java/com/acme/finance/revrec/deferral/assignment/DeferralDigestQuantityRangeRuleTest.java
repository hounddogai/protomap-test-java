package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralDigestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        DeferralDigestQuantityRangeRule rule = new DeferralDigestQuantityRangeRule(80, 1000);
        DeferralDigest item = DeferralDigests.newDeferralDigest("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
