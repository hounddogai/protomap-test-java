package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalStandalonePriceVarianceAdjuster(
        double step) implements GlobalStandalonePriceVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalStandalonePriceVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
