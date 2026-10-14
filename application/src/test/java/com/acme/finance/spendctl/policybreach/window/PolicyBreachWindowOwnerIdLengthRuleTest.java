package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachWindowOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PolicyBreachWindowOwnerIdLengthRule rule = new PolicyBreachWindowOwnerIdLengthRule(86400);
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
