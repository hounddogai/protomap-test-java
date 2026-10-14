package com.acme.finance.taxops.taxlot.plan;

public record MinimumTaxLotSnapshotAdjuster(double minimum) implements TaxLotSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
