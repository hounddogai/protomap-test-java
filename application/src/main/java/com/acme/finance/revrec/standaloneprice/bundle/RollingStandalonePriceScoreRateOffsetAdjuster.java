package com.acme.finance.revrec.standaloneprice.bundle;

public record RollingStandalonePriceScoreRateOffsetAdjuster(
        double weight) implements RollingStandalonePriceScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(RollingStandalonePriceScore item, double value) {
        return value + item.getRate() * weight;
    }
}
