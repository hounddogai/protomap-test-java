package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleManifestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyScheduleManifestLabelLengthRule rule = new LegacyScheduleManifestLabelLengthRule(1000);
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
