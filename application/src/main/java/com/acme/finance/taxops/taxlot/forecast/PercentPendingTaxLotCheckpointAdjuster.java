package com.acme.finance.taxops.taxlot.forecast;

public record PercentPendingTaxLotCheckpointAdjuster(double percent) implements PendingTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingTaxLotCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
