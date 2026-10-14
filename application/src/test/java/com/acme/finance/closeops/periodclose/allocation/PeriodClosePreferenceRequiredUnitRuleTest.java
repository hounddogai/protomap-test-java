package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodClosePreferenceRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PeriodClosePreferenceRequiredUnitRule rule = new PeriodClosePreferenceRequiredUnitRule("period close preference needs this field");
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
