package com.acme.finance.taxops.provision.threshold;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMetricFiscalPeriodLengthRule(int maxLength) implements ProvisionMetricRule {
    @Override
    public List<String> check(ProvisionMetric item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
