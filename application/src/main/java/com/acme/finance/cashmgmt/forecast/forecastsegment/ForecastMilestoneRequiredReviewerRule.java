package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record ForecastMilestoneRequiredReviewerRule(String message) implements ForecastMilestoneRule {
    @Override
    public List<String> check(ForecastMilestone item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
