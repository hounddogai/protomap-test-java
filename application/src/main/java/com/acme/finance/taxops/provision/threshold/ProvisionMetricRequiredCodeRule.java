package com.acme.finance.taxops.provision.threshold;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMetricRequiredCodeRule(String message) implements ProvisionMetricRule {
    @Override
    public List<String> check(ProvisionMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
