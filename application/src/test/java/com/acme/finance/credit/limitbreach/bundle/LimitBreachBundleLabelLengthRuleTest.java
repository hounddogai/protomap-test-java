package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LimitBreachBundleLabelLengthRule rule = new LimitBreachBundleLabelLengthRule(32);
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
