package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationClaimRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LenientAmortizationClaimRevisionRangeRule rule = new LenientAmortizationClaimRevisionRangeRule(120, 1000);
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
