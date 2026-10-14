package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStatutoryReturnVarianceMarginRangeRule(
        double min,
        double max) implements PrimaryStatutoryReturnVarianceRule {
    @Override
    public List<String> check(PrimaryStatutoryReturnVariance item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
