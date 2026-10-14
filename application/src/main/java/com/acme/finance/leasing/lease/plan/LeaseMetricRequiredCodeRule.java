package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record LeaseMetricRequiredCodeRule(String message) implements LeaseMetricRule {
    @Override
    public List<String> check(LeaseMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
