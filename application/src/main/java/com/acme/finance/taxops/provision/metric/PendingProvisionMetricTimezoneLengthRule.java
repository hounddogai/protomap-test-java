package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionMetricTimezoneLengthRule(int maxLength) implements PendingProvisionMetricRule {
    @Override
    public List<String> check(PendingProvisionMetric item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
