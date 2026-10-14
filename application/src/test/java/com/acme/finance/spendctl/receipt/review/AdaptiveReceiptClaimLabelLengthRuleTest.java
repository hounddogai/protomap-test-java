package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveReceiptClaimLabelLengthRule rule = new AdaptiveReceiptClaimLabelLengthRule(16);
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
