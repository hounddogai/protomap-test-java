package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalFilingEstimateCodePrefixRule(String prefix) implements SeasonalFilingEstimateRule {
    @Override
    public List<String> check(SeasonalFilingEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
