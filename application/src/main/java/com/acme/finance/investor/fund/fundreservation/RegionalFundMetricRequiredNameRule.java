package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundMetricRequiredNameRule(String message) implements RegionalFundMetricRule {
    @Override
    public List<String> check(RegionalFundMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
