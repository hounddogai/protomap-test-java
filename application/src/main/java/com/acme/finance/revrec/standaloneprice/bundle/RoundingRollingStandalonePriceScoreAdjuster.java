package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingStandalonePriceScoreAdjuster(double step) implements RollingStandalonePriceScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingStandalonePriceScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
