package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMetricRequiredCodeRule(String message) implements PeriodCloseMetricRule {
    @Override
    public List<String> check(PeriodCloseMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
