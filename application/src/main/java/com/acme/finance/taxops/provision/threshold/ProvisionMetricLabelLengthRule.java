package com.acme.finance.taxops.provision.threshold;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMetricLabelLengthRule(int maxLength) implements ProvisionMetricRule {
    @Override
    public List<String> check(ProvisionMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
