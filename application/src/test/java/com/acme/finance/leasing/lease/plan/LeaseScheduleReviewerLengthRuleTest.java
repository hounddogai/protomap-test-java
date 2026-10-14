package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScheduleReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        LeaseScheduleReviewerLengthRule rule = new LeaseScheduleReviewerLengthRule(64);
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
