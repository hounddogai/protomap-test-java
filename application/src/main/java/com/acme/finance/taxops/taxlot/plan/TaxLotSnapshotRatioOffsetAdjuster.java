package com.acme.finance.taxops.taxlot.plan;

public record TaxLotSnapshotRatioOffsetAdjuster(double weight) implements TaxLotSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(TaxLotSnapshot item, double value) {
        return value + item.getRatio() * weight;
    }
}
