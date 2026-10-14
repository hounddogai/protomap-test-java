package com.acme.finance.revrec.standaloneprice.draft;

public record PercentStandalonePriceDraftAdjuster(double percent) implements StandalonePriceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
