package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCreditLineBundleRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        RollingCreditLineBundleRequiredCategoryRule rule = new RollingCreditLineBundleRequiredCategoryRule("rolling credit line bundle needs this field");
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
