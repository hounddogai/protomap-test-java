package com.acme.finance.taxops.taxlot.bundle;

public record TaxLotBundleCreatedAtOffsetAdjuster(double weight) implements TaxLotBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(TaxLotBundle item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
