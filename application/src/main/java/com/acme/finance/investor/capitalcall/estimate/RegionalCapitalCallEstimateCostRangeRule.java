package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallEstimateCostRangeRule(
        double min,
        double max) implements RegionalCapitalCallEstimateRule {
    @Override
    public List<String> check(RegionalCapitalCallEstimate item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
