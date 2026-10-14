package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationOverrideRequiredLabelRule(
        String message) implements WeightedAmortizationOverrideRule {
    @Override
    public List<String> check(WeightedAmortizationOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
