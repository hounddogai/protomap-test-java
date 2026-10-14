package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementScheduleReviewerLengthRule(int maxLength) implements RemeasurementScheduleRule {
    @Override
    public List<String> check(RemeasurementSchedule item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
