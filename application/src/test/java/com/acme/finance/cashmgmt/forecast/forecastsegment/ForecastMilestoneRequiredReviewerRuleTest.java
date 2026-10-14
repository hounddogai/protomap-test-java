package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastMilestoneRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ForecastMilestoneRequiredReviewerRule rule = new ForecastMilestoneRequiredReviewerRule("forecast milestone needs this field");
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
