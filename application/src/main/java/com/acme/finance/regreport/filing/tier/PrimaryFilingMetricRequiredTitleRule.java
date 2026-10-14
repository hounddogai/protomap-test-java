package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingMetricRequiredTitleRule(String message) implements PrimaryFilingMetricRule {
    @Override
    public List<String> check(PrimaryFilingMetric item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
