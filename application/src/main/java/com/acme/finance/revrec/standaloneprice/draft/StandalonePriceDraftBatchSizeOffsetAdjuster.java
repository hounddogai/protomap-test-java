package com.acme.finance.revrec.standaloneprice.draft;

public record StandalonePriceDraftBatchSizeOffsetAdjuster(double weight) implements StandalonePriceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceDraft item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
