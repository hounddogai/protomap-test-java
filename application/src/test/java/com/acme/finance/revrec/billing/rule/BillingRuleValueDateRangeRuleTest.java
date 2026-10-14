package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingRuleValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BillingRuleValueDateRangeRule rule = new BillingRuleValueDateRangeRule(32, 1000);
        BillingRule item = BillingRules.newBillingRule("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
