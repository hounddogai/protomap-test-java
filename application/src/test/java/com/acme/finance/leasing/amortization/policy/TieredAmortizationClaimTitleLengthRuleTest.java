package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredAmortizationClaimTitleLengthRule rule = new TieredAmortizationClaimTitleLengthRule(32);
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
