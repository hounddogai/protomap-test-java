package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementScheduleRequiredReviewerRule(String message) implements RemeasurementScheduleRule {
    @Override
    public List<String> check(RemeasurementSchedule item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
