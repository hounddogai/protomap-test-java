package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleManifestRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ScheduleManifestRequiredContactEmailRule rule = new ScheduleManifestRequiredContactEmailRule("schedule manifest needs this field");
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
