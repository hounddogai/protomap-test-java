package com.acme.finance.taxops.filing.adjustment;

public record FilingVarianceCreatedAtOffsetAdjuster(double weight) implements FilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(FilingVariance item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
