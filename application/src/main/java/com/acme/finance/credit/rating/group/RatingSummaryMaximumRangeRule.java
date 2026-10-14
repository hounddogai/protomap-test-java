package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public record RatingSummaryMaximumRangeRule(double min, double max) implements RatingSummaryRule {
    @Override
    public List<String> check(RatingSummary item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
