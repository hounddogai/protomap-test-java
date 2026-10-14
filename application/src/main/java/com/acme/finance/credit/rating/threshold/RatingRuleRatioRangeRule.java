package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public record RatingRuleRatioRangeRule(double min, double max) implements RatingRuleRule {
    @Override
    public List<String> check(RatingRule item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
