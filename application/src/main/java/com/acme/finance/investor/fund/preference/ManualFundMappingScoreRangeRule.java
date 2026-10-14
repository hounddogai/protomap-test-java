package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualFundMappingScoreRangeRule(double min, double max) implements ManualFundMappingRule {
    @Override
    public List<String> check(ManualFundMapping item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
