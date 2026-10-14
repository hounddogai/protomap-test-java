package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationClaimCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ManualAmortizationClaimCeilingRangeRule rule = new ManualAmortizationClaimCeilingRangeRule(5.5, 3323.4);
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("x", "y");
        item.setCeiling(3324.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
