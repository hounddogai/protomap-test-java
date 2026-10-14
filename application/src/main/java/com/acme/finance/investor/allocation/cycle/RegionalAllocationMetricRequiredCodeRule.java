package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationMetricRequiredCodeRule(String message) implements RegionalAllocationMetricRule {
    @Override
    public List<String> check(RegionalAllocationMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
