package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        VarianceBundleRequiredNameRule rule = new VarianceBundleRequiredNameRule("variance bundle needs an entry");
        VarianceBundle item = VarianceBundles.newVarianceBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
