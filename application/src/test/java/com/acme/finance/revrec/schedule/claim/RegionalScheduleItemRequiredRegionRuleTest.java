package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScheduleItemRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        RegionalScheduleItemRequiredRegionRule rule = new RegionalScheduleItemRequiredRegionRule("regional schedule item needs a value");
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
