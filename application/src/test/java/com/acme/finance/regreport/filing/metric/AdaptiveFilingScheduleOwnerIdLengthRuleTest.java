package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFilingScheduleOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        AdaptiveFilingScheduleOwnerIdLengthRule rule = new AdaptiveFilingScheduleOwnerIdLengthRule(86400);
        AdaptiveFilingSchedule item = AdaptiveFilingSchedules.newAdaptiveFilingSchedule("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
