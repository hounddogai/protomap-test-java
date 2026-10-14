package com.acme.finance.revrec.standaloneprice.preference;

public record StandalonePriceSummaryWindowDaysOffsetAdjuster(double weight) implements StandalonePriceSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceSummary item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
