package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMetricRequiredNameRule(String message) implements PeriodCloseMetricRule {
    @Override
    public List<String> check(PeriodCloseMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
