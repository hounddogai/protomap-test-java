package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalForecastRequiredLabelRule(String message) implements SeasonalJournalForecastRule {
    @Override
    public List<String> check(SeasonalJournalForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
