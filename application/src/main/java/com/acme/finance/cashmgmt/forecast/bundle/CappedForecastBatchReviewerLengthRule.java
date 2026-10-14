package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedForecastBatchReviewerLengthRule(int maxLength) implements CappedForecastBatchRule {
    @Override
    public List<String> check(CappedForecastBatch item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
