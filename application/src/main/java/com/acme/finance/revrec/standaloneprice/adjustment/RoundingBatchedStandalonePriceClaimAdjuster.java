package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedStandalonePriceClaimAdjuster(double step) implements BatchedStandalonePriceClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedStandalonePriceClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
