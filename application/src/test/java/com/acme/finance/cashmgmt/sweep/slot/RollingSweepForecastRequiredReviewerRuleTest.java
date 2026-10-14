package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSweepForecastRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        RollingSweepForecastRequiredReviewerRule rule = new RollingSweepForecastRequiredReviewerRule("rolling sweep forecast needs a value");
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
