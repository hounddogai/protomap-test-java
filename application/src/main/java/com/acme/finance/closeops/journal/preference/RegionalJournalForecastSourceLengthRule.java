package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalForecastSourceLengthRule(int maxLength) implements RegionalJournalForecastRule {
    @Override
    public List<String> check(RegionalJournalForecast item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
