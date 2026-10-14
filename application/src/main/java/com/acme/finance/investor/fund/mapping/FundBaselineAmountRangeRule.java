package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record FundBaselineAmountRangeRule(double min, double max) implements FundBaselineRule {
    @Override
    public List<String> check(FundBaseline item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
