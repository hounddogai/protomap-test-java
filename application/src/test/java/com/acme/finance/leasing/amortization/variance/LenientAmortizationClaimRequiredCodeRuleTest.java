package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientAmortizationClaimRequiredCodeRule rule = new LenientAmortizationClaimRequiredCodeRule("lenient amortization claim needs this field");
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
