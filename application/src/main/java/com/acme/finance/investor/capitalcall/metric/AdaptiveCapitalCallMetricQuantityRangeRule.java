package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallMetricQuantityRangeRule(int min, int max) implements AdaptiveCapitalCallMetricRule {
    @Override
    public List<String> check(AdaptiveCapitalCallMetric item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
