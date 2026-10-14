package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PolicyBreachWindowRequiredTitleRule rule = new PolicyBreachWindowRequiredTitleRule("policy breach window needs a value");
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
