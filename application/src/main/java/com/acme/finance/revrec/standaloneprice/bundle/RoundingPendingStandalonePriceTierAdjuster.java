package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingStandalonePriceTierAdjuster(double step) implements PendingStandalonePriceTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingStandalonePriceTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
