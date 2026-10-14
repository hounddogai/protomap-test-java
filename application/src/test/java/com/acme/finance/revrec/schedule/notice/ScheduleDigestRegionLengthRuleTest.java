package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleDigestRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ScheduleDigestRegionLengthRule rule = new ScheduleDigestRegionLengthRule(80);
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
