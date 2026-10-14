package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotCheckpointAdjuster(double step) implements TaxLotCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
