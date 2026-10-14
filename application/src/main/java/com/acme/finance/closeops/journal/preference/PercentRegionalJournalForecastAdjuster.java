package com.acme.finance.closeops.journal.preference;

public record PercentRegionalJournalForecastAdjuster(double percent) implements RegionalJournalForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalJournalForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
