package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceBundleRequiredCodeRule rule = new VarianceBundleRequiredCodeRule("variance bundle needs a value");
        VarianceBundle item = VarianceBundles.newVarianceBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
