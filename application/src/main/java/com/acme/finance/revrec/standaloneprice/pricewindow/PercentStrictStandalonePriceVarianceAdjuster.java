package com.acme.finance.revrec.standaloneprice.pricewindow;

public record PercentStrictStandalonePriceVarianceAdjuster(
        double percent) implements StrictStandalonePriceVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictStandalonePriceVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
