package com.acme.finance.taxops.nexus.recorditem;

public record DefaultNexusBatchLimitOffsetAdjuster(double weight) implements DefaultNexusBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(DefaultNexusBatch item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
