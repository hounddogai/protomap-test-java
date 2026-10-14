package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAmortizationClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualAmortizationClaimRequiredLabelRule rule = new ManualAmortizationClaimRequiredLabelRule("manual amortization claim needs an entry");
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
