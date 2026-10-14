package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentVarianceCodePrefixRule(String prefix) implements CommitmentVarianceRule {
    @Override
    public List<String> check(CommitmentVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
