package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceWindowAdjuster(double step) implements StandalonePriceWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
