package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScheduleManifestTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LegacyScheduleManifestTenorDaysRangeRule rule = new LegacyScheduleManifestTenorDaysRangeRule(32, 255);
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
