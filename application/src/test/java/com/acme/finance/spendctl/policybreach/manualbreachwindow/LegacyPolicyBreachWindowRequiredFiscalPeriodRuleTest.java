package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        LegacyPolicyBreachWindowRequiredFiscalPeriodRule rule = new LegacyPolicyBreachWindowRequiredFiscalPeriodRule("legacy policy breach window needs a value");
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
