package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingTargetPriorityRangeRule(int min, int max) implements RatingTargetRule {
    @Override
    public List<String> check(RatingTarget item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
