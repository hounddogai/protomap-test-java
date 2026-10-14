package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentSummaryCodePrefixRule(String prefix) implements CommitmentSummaryRule {
    @Override
    public List<String> check(CommitmentSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
