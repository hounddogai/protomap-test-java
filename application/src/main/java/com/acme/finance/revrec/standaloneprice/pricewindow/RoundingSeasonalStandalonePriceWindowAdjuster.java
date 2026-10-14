package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalStandalonePriceWindowAdjuster(
        double step) implements SeasonalStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalStandalonePriceWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
