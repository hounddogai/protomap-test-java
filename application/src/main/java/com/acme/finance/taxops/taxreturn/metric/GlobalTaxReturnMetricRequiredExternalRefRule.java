package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnMetricRequiredExternalRefRule(String message) implements GlobalTaxReturnMetricRule {
    @Override
    public List<String> check(GlobalTaxReturnMetric item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
