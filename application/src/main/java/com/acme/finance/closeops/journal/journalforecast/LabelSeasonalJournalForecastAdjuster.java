package com.acme.finance.closeops.journal.journalforecast;

import java.util.Map;

public record LabelSeasonalJournalForecastAdjuster(
        Map<String, Double> factors) implements SeasonalJournalForecastModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalJournalForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
