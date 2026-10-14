package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundTargetMaximumRangeRule(double min, double max) implements LegacyFundTargetRule {
    @Override
    public List<String> check(LegacyFundTarget item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
