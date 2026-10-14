package com.acme.finance.spendctl.spendlimit.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitBundleCodeLengthRule rule = new SpendLimitBundleCodeLengthRule(1000);
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
