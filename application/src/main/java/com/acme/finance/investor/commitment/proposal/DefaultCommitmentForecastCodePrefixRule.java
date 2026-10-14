package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultCommitmentForecastCodePrefixRule(String prefix) implements DefaultCommitmentForecastRule {
    @Override
    public List<String> check(DefaultCommitmentForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
