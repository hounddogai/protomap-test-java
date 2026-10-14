package com.acme.finance.closeops.journal.preference;

public record RegionalJournalForecastWindowDaysOffsetAdjuster(double weight) implements RegionalJournalForecastStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(RegionalJournalForecast item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
