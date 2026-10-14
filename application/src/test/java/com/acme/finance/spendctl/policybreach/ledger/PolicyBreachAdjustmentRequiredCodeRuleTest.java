package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PolicyBreachAdjustmentRequiredCodeRule rule = new PolicyBreachAdjustmentRequiredCodeRule("policy breach adjustment needs this field");
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
