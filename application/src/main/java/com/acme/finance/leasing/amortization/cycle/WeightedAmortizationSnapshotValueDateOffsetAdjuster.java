package com.acme.finance.leasing.amortization.cycle;

public record WeightedAmortizationSnapshotValueDateOffsetAdjuster(
        double weight) implements WeightedAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(WeightedAmortizationSnapshot item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
