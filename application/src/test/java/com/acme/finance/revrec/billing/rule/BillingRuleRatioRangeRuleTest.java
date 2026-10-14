package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingRuleRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        BillingRuleRatioRangeRule rule = new BillingRuleRatioRangeRule(2.7, 1056.4);
        BillingRule item = BillingRules.newBillingRule("x", "y");
        item.setRatio(1057.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
