package com.acme.finance.closeops.journal.preference;

import java.util.Map;

public record SourceRegionalJournalForecastAdjuster(
        Map<String, Double> factors) implements RegionalJournalForecastStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RegionalJournalForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
