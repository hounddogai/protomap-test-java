package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public record FundEstimateUpdatedAtRangeRule(int min, int max) implements FundEstimateRule {
    @Override
    public List<String> check(FundEstimate item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
