package com.acme.finance.revrec.standaloneprice.window;

public record PercentAdaptiveStandalonePriceWindowAdjuster(
        double percent) implements AdaptiveStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveStandalonePriceWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
