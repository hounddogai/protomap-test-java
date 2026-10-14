package com.acme.finance.taxops.provision.threshold;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMetricCodeLengthRule(int maxLength) implements ProvisionMetricRule {
    @Override
    public List<String> check(ProvisionMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
