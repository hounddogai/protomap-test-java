package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationBundleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AmortizationBundleNameLengthRule rule = new AmortizationBundleNameLengthRule(32);
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
