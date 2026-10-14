package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodClosePreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodClosePreferenceCodeLengthRule rule = new PeriodClosePreferenceCodeLengthRule(255);
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
