package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationOverrideLabelLengthRule(int maxLength) implements WeightedAmortizationOverrideRule {
    @Override
    public List<String> check(WeightedAmortizationOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
