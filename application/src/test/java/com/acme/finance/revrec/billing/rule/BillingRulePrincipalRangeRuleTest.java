package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        BillingRulePrincipalRangeRule rule = new BillingRulePrincipalRangeRule(1.3, 920.2);
        BillingRule item = BillingRules.newBillingRule("x", "y");
        item.setPrincipal(921.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
