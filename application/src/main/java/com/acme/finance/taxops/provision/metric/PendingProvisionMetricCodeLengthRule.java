package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionMetricCodeLengthRule(int maxLength) implements PendingProvisionMetricRule {
    @Override
    public List<String> check(PendingProvisionMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
