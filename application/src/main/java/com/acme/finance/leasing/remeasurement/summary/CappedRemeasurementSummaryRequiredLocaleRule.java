package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementSummaryRequiredLocaleRule(String message) implements CappedRemeasurementSummaryRule {
    @Override
    public List<String> check(CappedRemeasurementSummary item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
