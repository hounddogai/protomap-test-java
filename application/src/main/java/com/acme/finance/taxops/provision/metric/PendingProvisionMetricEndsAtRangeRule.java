package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionMetricEndsAtRangeRule(int min, int max) implements PendingProvisionMetricRule {
    @Override
    public List<String> check(PendingProvisionMetric item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
