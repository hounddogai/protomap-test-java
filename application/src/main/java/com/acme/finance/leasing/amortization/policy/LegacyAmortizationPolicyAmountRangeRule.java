package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationPolicyAmountRangeRule(double min, double max) implements LegacyAmortizationPolicyRule {
    @Override
    public List<String> check(LegacyAmortizationPolicy item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
