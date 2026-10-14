package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundMetricRequiredCodeRule(String message) implements RegionalFundMetricRule {
    @Override
    public List<String> check(RegionalFundMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
