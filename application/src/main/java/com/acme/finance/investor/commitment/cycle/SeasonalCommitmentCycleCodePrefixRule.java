package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCommitmentCycleCodePrefixRule(String prefix) implements SeasonalCommitmentCycleRule {
    @Override
    public List<String> check(SeasonalCommitmentCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
