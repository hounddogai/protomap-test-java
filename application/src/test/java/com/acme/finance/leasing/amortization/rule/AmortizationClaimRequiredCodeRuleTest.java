package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationClaimRequiredCodeRule rule = new AmortizationClaimRequiredCodeRule("amortization claim needs a value");
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
