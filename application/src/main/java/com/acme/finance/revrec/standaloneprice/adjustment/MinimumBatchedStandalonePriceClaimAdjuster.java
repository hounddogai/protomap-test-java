package com.acme.finance.revrec.standaloneprice.adjustment;

public record MinimumBatchedStandalonePriceClaimAdjuster(
        double minimum) implements BatchedStandalonePriceClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedStandalonePriceClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
