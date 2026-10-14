package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleDigestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ScheduleDigestRevisionRangeRule rule = new ScheduleDigestRevisionRangeRule(64, 255);
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
