package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyPolicyBreachWindowNameLengthRule rule = new LegacyPolicyBreachWindowNameLengthRule(120);
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
