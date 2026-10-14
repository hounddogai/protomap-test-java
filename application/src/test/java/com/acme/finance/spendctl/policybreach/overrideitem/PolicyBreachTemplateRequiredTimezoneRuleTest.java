package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachTemplateRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        PolicyBreachTemplateRequiredTimezoneRule rule = new PolicyBreachTemplateRequiredTimezoneRule("policy breach template needs an entry");
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
