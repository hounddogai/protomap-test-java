package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AmortizationBundleRequiredNameRule rule = new AmortizationBundleRequiredNameRule("amortization bundle needs a value");
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
