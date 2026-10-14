package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record AllocationMetricRequiredNameRule(String message) implements AllocationMetricRule {
    @Override
    public List<String> check(AllocationMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
