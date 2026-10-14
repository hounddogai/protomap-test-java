package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredAmortizationClaimCodeLengthRule rule = new TieredAmortizationClaimCodeLengthRule(80);
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
