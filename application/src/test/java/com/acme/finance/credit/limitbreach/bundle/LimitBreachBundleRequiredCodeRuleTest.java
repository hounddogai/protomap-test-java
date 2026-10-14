package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachBundleRequiredCodeRule rule = new LimitBreachBundleRequiredCodeRule("limit breach bundle needs this field");
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
