package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AdaptiveReceiptClaimSequenceRangeRule rule = new AdaptiveReceiptClaimSequenceRangeRule(64, 80);
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
