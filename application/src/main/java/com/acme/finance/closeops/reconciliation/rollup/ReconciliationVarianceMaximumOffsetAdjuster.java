package com.acme.finance.closeops.reconciliation.rollup;

public record ReconciliationVarianceMaximumOffsetAdjuster(double weight) implements ReconciliationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(ReconciliationVariance item, double value) {
        return value + item.getMaximum() * weight;
    }
}
