package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalForecastRequiredCodeRule(String message) implements RegionalJournalForecastRule {
    @Override
    public List<String> check(RegionalJournalForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
