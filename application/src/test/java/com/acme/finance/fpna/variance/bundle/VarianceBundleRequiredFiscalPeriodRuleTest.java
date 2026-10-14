package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBundleRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        VarianceBundleRequiredFiscalPeriodRule rule = new VarianceBundleRequiredFiscalPeriodRule("variance bundle needs a value");
        VarianceBundle item = VarianceBundles.newVarianceBundle("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
