package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationMetricRequiredLocaleRule(String message) implements ReconciliationMetricRule {
    @Override
    public List<String> check(ReconciliationMetric item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
