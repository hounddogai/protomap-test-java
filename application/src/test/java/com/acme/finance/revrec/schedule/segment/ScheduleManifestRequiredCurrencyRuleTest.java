package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleManifestRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ScheduleManifestRequiredCurrencyRule rule = new ScheduleManifestRequiredCurrencyRule("schedule manifest needs this field");
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
