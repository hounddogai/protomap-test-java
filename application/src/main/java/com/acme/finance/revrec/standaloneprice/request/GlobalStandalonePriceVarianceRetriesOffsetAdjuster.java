package com.acme.finance.revrec.standaloneprice.request;

public record GlobalStandalonePriceVarianceRetriesOffsetAdjuster(
        double weight) implements GlobalStandalonePriceVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(GlobalStandalonePriceVariance item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
