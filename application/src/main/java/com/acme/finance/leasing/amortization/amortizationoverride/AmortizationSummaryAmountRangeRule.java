package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record AmortizationSummaryAmountRangeRule(double min, double max) implements AmortizationSummaryRule {
    @Override
    public List<String> check(AmortizationSummary item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
