package com.acme.finance.revrec.standaloneprice.request;

public record PercentGlobalStandalonePriceVarianceAdjuster(
        double percent) implements GlobalStandalonePriceVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalStandalonePriceVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
