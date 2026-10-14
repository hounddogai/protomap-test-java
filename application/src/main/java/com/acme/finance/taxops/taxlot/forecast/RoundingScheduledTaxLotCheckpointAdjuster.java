package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledTaxLotCheckpointAdjuster(double step) implements ScheduledTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledTaxLotCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
