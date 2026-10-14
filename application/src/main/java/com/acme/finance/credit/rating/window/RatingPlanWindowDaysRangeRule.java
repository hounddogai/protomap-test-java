package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingPlanWindowDaysRangeRule(int min, int max) implements RatingPlanRule {
    @Override
    public List<String> check(RatingPlan item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
