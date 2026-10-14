package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationOverrideCodeLengthRule(int maxLength) implements WeightedAmortizationOverrideRule {
    @Override
    public List<String> check(WeightedAmortizationOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
