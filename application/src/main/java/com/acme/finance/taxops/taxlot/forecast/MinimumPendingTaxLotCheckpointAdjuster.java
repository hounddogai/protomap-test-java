package com.acme.finance.taxops.taxlot.forecast;

public record MinimumPendingTaxLotCheckpointAdjuster(double minimum) implements PendingTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingTaxLotCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
