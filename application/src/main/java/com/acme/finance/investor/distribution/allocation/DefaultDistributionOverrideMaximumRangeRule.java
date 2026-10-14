package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record DefaultDistributionOverrideMaximumRangeRule(
        double min,
        double max) implements DefaultDistributionOverrideRule {
    @Override
    public List<String> check(DefaultDistributionOverride item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
