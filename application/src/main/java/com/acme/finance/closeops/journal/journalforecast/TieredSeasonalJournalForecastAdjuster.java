package com.acme.finance.closeops.journal.journalforecast;

import java.util.List;

public record TieredSeasonalJournalForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalJournalForecastModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalJournalForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
