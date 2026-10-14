package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AmortizationClaimRequiredLabelRule rule = new AmortizationClaimRequiredLabelRule("amortization claim needs this field");
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
