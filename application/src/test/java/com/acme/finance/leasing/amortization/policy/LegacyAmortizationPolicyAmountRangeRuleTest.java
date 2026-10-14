package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        LegacyAmortizationPolicyAmountRangeRule rule = new LegacyAmortizationPolicyAmountRangeRule(4.5, 2674.4);
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("x", "y");
        item.setAmount(2675.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
