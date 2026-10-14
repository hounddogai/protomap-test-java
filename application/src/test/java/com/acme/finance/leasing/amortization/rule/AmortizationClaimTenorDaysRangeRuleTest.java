package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationClaimTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AmortizationClaimTenorDaysRangeRule rule = new AmortizationClaimTenorDaysRangeRule(80, 3600);
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
