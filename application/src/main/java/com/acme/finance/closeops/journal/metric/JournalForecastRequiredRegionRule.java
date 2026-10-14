package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalForecastRequiredRegionRule(String message) implements JournalForecastRule {
    @Override
    public List<String> check(JournalForecast item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
