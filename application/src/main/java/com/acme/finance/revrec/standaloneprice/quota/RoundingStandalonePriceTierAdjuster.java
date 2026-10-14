package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceTierAdjuster(double step) implements StandalonePriceTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
