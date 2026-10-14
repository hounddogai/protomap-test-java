package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public record RatingPreferenceCeilingRangeRule(double min, double max) implements RatingPreferenceRule {
    @Override
    public List<String> check(RatingPreference item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
