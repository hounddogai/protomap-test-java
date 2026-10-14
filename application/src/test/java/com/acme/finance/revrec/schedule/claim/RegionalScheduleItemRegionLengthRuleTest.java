package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScheduleItemRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RegionalScheduleItemRegionLengthRule rule = new RegionalScheduleItemRegionLengthRule(64);
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("x", "y");
        item.setRegion("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
