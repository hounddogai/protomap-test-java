package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyScheduleManifestNameLengthRule rule = new LegacyScheduleManifestNameLengthRule(64);
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
