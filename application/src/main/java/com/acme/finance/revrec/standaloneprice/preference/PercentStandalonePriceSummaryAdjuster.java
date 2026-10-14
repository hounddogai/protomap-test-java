package com.acme.finance.revrec.standaloneprice.preference;

public record PercentStandalonePriceSummaryAdjuster(double percent) implements StandalonePriceSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
