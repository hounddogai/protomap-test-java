package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundMappingThresholdRangeRule(double min, double max) implements FundMappingRule {
    @Override
    public List<String> check(FundMapping item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
