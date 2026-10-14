package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionMetricRequiredNameRule(String message) implements PendingProvisionMetricRule {
    @Override
    public List<String> check(PendingProvisionMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
