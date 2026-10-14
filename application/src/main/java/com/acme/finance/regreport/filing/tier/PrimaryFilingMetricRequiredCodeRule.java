package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingMetricRequiredCodeRule(String message) implements PrimaryFilingMetricRule {
    @Override
    public List<String> check(PrimaryFilingMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
