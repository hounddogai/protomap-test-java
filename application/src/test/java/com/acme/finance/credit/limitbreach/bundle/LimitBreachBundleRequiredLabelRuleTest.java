package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LimitBreachBundleRequiredLabelRule rule = new LimitBreachBundleRequiredLabelRule("limit breach bundle needs a value");
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
