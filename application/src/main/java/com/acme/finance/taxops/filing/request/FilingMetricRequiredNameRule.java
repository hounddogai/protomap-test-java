package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public record FilingMetricRequiredNameRule(String message) implements FilingMetricRule {
    @Override
    public List<String> check(FilingMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
