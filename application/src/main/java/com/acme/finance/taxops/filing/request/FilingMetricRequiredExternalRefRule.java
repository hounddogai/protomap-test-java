package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public record FilingMetricRequiredExternalRefRule(String message) implements FilingMetricRule {
    @Override
    public List<String> check(FilingMetric item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
