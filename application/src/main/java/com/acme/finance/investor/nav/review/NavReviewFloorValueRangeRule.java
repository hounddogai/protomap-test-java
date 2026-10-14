package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavReviewFloorValueRangeRule(double min, double max) implements NavReviewRule {
    @Override
    public List<String> check(NavReview item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
