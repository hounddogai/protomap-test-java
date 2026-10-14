package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationTierMarginRangeRule(double min, double max) implements AmortizationTierRule {
    @Override
    public List<String> check(AmortizationTier item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
