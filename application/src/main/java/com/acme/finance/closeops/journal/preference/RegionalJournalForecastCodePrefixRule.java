package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalJournalForecastCodePrefixRule(String prefix) implements RegionalJournalForecastRule {
    @Override
    public List<String> check(RegionalJournalForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
