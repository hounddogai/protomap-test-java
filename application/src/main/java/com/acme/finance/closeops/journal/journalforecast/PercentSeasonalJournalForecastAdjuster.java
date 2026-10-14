package com.acme.finance.closeops.journal.journalforecast;

public record PercentSeasonalJournalForecastAdjuster(double percent) implements SeasonalJournalForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalJournalForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
