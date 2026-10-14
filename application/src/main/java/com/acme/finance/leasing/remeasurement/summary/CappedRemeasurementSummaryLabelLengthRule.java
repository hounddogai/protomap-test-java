package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementSummaryLabelLengthRule(int maxLength) implements CappedRemeasurementSummaryRule {
    @Override
    public List<String> check(CappedRemeasurementSummary item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
