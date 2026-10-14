package com.acme.finance.revrec.standaloneprice.adjustment;

public record BatchedStandalonePriceClaimGraceDaysOffsetAdjuster(
        double weight) implements BatchedStandalonePriceClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(BatchedStandalonePriceClaim item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
