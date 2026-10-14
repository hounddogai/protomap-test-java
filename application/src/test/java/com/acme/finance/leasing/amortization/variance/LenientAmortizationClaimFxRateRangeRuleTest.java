package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationClaimFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        LenientAmortizationClaimFxRateRangeRule rule = new LenientAmortizationClaimFxRateRangeRule(1.2, 2257.5);
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("x", "y");
        item.setFxRate(2259.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
