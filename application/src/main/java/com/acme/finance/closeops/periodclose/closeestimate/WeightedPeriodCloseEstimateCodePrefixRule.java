package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPeriodCloseEstimateCodePrefixRule(String prefix) implements WeightedPeriodCloseEstimateRule {
    @Override
    public List<String> check(WeightedPeriodCloseEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
