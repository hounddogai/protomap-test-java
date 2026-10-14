package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalForecastNameLengthRule(int maxLength) implements RollingJournalForecastRule {
    @Override
    public List<String> check(RollingJournalForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
