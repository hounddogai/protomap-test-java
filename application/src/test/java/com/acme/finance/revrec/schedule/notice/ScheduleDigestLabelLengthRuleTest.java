package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleDigestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduleDigestLabelLengthRule rule = new ScheduleDigestLabelLengthRule(1000);
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
