package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public record RatingMetricInterestRateRangeRule(double min, double max) implements RatingMetricRule {
    @Override
    public List<String> check(RatingMetric item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
