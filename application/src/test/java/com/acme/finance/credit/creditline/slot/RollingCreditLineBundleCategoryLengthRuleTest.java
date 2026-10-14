package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCreditLineBundleCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        RollingCreditLineBundleCategoryLengthRule rule = new RollingCreditLineBundleCategoryLengthRule(86400);
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("x", "y");
        item.setCategory("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
