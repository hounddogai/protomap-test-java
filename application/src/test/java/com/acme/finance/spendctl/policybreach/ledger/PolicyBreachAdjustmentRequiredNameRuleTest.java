package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PolicyBreachAdjustmentRequiredNameRule rule = new PolicyBreachAdjustmentRequiredNameRule("policy breach adjustment needs a value");
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
