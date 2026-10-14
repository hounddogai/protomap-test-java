package com.acme.finance.revrec.standaloneprice.pricewindow;

public record StandalonePriceBaselineBatchSizeOffsetAdjuster(double weight) implements StandalonePriceBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceBaseline item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
