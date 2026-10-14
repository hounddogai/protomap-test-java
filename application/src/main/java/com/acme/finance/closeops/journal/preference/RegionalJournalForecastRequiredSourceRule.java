package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalForecastRequiredSourceRule(String message) implements RegionalJournalForecastRule {
    @Override
    public List<String> check(RegionalJournalForecast item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
