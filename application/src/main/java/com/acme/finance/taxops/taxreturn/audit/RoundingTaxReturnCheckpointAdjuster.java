package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnCheckpointAdjuster(double step) implements TaxReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
