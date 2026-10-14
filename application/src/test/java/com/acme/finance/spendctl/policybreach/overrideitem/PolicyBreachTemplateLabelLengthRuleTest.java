package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachTemplateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PolicyBreachTemplateLabelLengthRule rule = new PolicyBreachTemplateLabelLengthRule(86400);
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
