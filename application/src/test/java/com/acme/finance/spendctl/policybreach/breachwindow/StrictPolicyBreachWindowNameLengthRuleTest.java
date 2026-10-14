package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictPolicyBreachWindowNameLengthRule rule = new StrictPolicyBreachWindowNameLengthRule(64);
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
