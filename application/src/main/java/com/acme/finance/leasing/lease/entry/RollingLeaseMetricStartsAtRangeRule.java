package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingLeaseMetricStartsAtRangeRule(int min, int max) implements RollingLeaseMetricRule {
    @Override
    public List<String> check(RollingLeaseMetric item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
