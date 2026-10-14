package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastMilestoneReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        ForecastMilestoneReviewerLengthRule rule = new ForecastMilestoneReviewerLengthRule(1000);
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
