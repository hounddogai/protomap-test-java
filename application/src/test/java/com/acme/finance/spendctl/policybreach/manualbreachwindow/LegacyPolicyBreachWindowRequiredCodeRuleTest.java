package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyPolicyBreachWindowRequiredCodeRule rule = new LegacyPolicyBreachWindowRequiredCodeRule("legacy policy breach window needs this field");
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
