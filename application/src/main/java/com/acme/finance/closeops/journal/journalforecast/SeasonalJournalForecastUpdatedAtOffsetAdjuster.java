package com.acme.finance.closeops.journal.journalforecast;

public record SeasonalJournalForecastUpdatedAtOffsetAdjuster(double weight) implements SeasonalJournalForecastModifier {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(SeasonalJournalForecast item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
