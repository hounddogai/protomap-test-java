package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultCommitmentThresholdCodePrefixRule(String prefix) implements DefaultCommitmentThresholdRule {
    @Override
    public List<String> check(DefaultCommitmentThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
