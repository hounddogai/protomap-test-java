package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTemplateCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PolicyBreachTemplateCreatedAtRangeRule rule = new PolicyBreachTemplateCreatedAtRangeRule(16, 80);
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("x", "y");
        item.setCreatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
