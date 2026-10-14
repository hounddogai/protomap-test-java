package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceOverrideAdjuster(double step) implements StandalonePriceOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
