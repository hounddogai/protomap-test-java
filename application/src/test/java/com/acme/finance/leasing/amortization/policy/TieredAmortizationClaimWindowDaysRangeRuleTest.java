package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        TieredAmortizationClaimWindowDaysRangeRule rule = new TieredAmortizationClaimWindowDaysRangeRule(1000, 86400);
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
