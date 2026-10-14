package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationPolicyCodeLengthRule rule = new AmortizationPolicyCodeLengthRule(1000);
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
