package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationSummaryMinimumRangeRule(
        double min,
        double max) implements LenientAmortizationSummaryRule {
    @Override
    public List<String> check(LenientAmortizationSummary item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
