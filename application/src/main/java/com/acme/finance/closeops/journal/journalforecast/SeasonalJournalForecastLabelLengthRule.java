package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalForecastLabelLengthRule(int maxLength) implements SeasonalJournalForecastRule {
    @Override
    public List<String> check(SeasonalJournalForecast item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
