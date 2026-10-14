package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundMetricRequiredNameRule(String message) implements FundMetricRule {
    @Override
    public List<String> check(FundMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
