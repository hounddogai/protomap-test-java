package com.acme.finance.revrec.standaloneprice.bundle;

public record StandalonePriceBundleCapacityOffsetAdjuster(double weight) implements StandalonePriceBundleModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceBundle item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
