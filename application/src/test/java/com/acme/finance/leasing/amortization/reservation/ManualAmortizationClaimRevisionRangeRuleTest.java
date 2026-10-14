package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationClaimRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ManualAmortizationClaimRevisionRangeRule rule = new ManualAmortizationClaimRevisionRangeRule(64, 120);
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
