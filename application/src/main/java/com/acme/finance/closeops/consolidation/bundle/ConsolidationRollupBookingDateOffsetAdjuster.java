package com.acme.finance.closeops.consolidation.bundle;

public record ConsolidationRollupBookingDateOffsetAdjuster(double weight) implements ConsolidationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ConsolidationRollup item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
