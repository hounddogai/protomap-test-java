package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record FundTierCeilingRangeRule(double min, double max) implements FundTierRule {
    @Override
    public List<String> check(FundTier item) {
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
