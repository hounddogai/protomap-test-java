package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public record CommitmentForecastMinimumRangeRule(double min, double max) implements CommitmentForecastRule {
    @Override
    public List<String> check(CommitmentForecast item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
