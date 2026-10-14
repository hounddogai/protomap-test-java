package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceGroupAdjuster(double step) implements StandalonePriceGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
