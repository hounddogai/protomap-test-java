package com.acme.finance.investor.nav.proposal;

public record WeightedNavEntryQuantityOffsetAdjuster(double weight) implements WeightedNavEntryModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(WeightedNavEntry item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
