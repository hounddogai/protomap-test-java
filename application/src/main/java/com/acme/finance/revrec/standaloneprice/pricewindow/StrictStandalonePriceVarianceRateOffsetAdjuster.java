package com.acme.finance.revrec.standaloneprice.pricewindow;

public record StrictStandalonePriceVarianceRateOffsetAdjuster(
        double weight) implements StrictStandalonePriceVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(StrictStandalonePriceVariance item, double value) {
        return value + item.getRate() * weight;
    }
}
