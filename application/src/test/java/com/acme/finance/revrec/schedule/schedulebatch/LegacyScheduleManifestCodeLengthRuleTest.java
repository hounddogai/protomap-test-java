package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyScheduleManifestCodeLengthRule rule = new LegacyScheduleManifestCodeLengthRule(64);
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
