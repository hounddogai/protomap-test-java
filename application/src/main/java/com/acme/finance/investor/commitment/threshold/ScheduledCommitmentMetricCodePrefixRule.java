package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledCommitmentMetricCodePrefixRule(String prefix) implements ScheduledCommitmentMetricRule {
    @Override
    public List<String> check(ScheduledCommitmentMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
