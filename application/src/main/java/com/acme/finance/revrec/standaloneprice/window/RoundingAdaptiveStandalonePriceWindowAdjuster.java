package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveStandalonePriceWindowAdjuster(
        double step) implements AdaptiveStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveStandalonePriceWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
