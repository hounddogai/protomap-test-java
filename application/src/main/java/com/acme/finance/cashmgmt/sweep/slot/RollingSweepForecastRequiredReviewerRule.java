package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingSweepForecastRequiredReviewerRule(String message) implements RollingSweepForecastRule {
    @Override
    public List<String> check(RollingSweepForecast item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
