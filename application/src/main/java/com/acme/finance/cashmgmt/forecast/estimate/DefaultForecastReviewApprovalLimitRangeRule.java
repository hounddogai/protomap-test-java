package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultForecastReviewApprovalLimitRangeRule(double min, double max) implements DefaultForecastReviewRule {
    @Override
    public List<String> check(DefaultForecastReview item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
