package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalJournalForecastCodePrefixRule(String prefix) implements SeasonalJournalForecastRule {
    @Override
    public List<String> check(SeasonalJournalForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
