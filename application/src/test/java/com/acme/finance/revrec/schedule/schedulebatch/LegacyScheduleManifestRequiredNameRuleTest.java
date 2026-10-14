package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyScheduleManifestRequiredNameRule rule = new LegacyScheduleManifestRequiredNameRule("legacy schedule manifest needs this field");
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
