package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AmortizationPolicyRequiredNameRule rule = new AmortizationPolicyRequiredNameRule("amortization policy needs an entry");
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
