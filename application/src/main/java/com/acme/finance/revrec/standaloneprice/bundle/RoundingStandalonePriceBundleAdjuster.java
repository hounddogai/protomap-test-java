package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceBundleAdjuster(double step) implements StandalonePriceBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
