package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementScheduleReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        RemeasurementScheduleReviewerLengthRule rule = new RemeasurementScheduleReviewerLengthRule(16);
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("x", "y");
        item.setReviewer("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
