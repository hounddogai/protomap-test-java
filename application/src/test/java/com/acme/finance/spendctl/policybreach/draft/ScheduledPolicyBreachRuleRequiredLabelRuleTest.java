package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledPolicyBreachRuleRequiredLabelRule rule = new ScheduledPolicyBreachRuleRequiredLabelRule("scheduled policy breach rule needs an entry");
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
