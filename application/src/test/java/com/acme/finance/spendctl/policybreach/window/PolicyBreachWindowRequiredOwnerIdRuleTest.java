package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachWindowRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PolicyBreachWindowRequiredOwnerIdRule rule = new PolicyBreachWindowRequiredOwnerIdRule("policy breach window needs an entry");
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
