package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBundleRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        VarianceBundleRequiredCategoryRule rule = new VarianceBundleRequiredCategoryRule("variance bundle needs this field");
        VarianceBundle item = VarianceBundles.newVarianceBundle("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
