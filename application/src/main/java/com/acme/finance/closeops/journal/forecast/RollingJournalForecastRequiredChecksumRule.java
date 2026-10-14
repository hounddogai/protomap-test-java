package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalForecastRequiredChecksumRule(String message) implements RollingJournalForecastRule {
    @Override
    public List<String> check(RollingJournalForecast item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
