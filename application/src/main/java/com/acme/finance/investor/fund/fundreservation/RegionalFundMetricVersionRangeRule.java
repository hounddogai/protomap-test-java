package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundMetricVersionRangeRule(int min, int max) implements RegionalFundMetricRule {
    @Override
    public List<String> check(RegionalFundMetric item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
