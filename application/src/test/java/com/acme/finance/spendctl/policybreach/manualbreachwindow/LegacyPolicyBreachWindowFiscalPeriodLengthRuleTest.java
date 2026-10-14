package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        LegacyPolicyBreachWindowFiscalPeriodLengthRule rule = new LegacyPolicyBreachWindowFiscalPeriodLengthRule(255);
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
