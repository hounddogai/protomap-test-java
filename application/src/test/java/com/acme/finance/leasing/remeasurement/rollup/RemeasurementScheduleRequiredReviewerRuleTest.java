package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementScheduleRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        RemeasurementScheduleRequiredReviewerRule rule = new RemeasurementScheduleRequiredReviewerRule("remeasurement schedule needs an entry");
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
