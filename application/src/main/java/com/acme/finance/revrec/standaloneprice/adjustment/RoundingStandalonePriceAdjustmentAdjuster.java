package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceAdjustmentAdjuster(double step) implements StandalonePriceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
