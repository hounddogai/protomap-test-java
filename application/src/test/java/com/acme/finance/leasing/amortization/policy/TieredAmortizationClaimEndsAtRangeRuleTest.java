package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        TieredAmortizationClaimEndsAtRangeRule rule = new TieredAmortizationClaimEndsAtRangeRule(16, 86400);
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
