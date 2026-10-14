package com.acme.finance.taxops.taxlot.plan;

public record PercentTaxLotSnapshotAdjuster(double percent) implements TaxLotSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
