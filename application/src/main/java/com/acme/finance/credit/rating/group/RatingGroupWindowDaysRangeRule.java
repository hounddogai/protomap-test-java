package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public record RatingGroupWindowDaysRangeRule(int min, int max) implements RatingGroupRule {
    @Override
    public List<String> check(RatingGroup item) {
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
