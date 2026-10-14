package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedTaxReturnCheckpointAdjuster(double step) implements CappedTaxReturnCheckpointFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedTaxReturnCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
