package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationPolicyRequiredCodeRule rule = new AmortizationPolicyRequiredCodeRule("amortization policy needs this field");
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
