package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingLeaseMetricRequiredTitleRule(String message) implements RollingLeaseMetricRule {
    @Override
    public List<String> check(RollingLeaseMetric item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
