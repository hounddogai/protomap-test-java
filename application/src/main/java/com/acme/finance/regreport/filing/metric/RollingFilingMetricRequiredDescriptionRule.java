package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingMetricRequiredDescriptionRule(String message) implements RollingFilingMetricRule {
    @Override
    public List<String> check(RollingFilingMetric item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
