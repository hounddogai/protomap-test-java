package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundBatchRatioRangeRule(double min, double max) implements FundBatchRule {
    @Override
    public List<String> check(FundBatch item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
