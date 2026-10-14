package com.acme.finance.taxops.taxlot.forecast;

public record CapScheduledTaxLotCheckpointAdjuster(double cap) implements ScheduledTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledTaxLotCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
