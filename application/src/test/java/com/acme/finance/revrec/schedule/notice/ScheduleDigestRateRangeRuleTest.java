package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleDigestRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ScheduleDigestRateRangeRule rule = new ScheduleDigestRateRangeRule(3.3, 3269.9);
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("x", "y");
        item.setRate(3271.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
