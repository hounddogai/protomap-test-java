package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachTemplateCodeLengthRule rule = new PolicyBreachTemplateCodeLengthRule(32);
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
