package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalFilingClaimCodePrefixRule(String prefix) implements SeasonalFilingClaimRule {
    @Override
    public List<String> check(SeasonalFilingClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
