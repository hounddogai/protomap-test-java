package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalForecastRetriesRangeRule(int min, int max) implements RegionalJournalForecastRule {
    @Override
    public List<String> check(RegionalJournalForecast item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
