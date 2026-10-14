package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveStandalonePriceBundleAdjuster(
        double step) implements AdaptiveStandalonePriceBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveStandalonePriceBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
