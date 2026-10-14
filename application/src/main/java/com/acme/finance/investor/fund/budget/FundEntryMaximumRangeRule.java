package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundEntryMaximumRangeRule(double min, double max) implements FundEntryRule {
    @Override
    public List<String> check(FundEntry item) {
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
