package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyPolicyBreachWindowRequiredLabelRule rule = new LegacyPolicyBreachWindowRequiredLabelRule("legacy policy breach window needs a value");
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
