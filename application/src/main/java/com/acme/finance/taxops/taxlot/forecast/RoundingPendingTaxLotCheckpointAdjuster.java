package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingTaxLotCheckpointAdjuster(double step) implements PendingTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingTaxLotCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
