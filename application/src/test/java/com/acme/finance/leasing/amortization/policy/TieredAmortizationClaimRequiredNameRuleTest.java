package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredAmortizationClaimRequiredNameRule rule = new TieredAmortizationClaimRequiredNameRule("tiered amortization claim needs a value");
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
