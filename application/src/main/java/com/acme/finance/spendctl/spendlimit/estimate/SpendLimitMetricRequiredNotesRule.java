package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitMetricRequiredNotesRule(String message) implements SpendLimitMetricRule {
    @Override
    public List<String> check(SpendLimitMetric item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
