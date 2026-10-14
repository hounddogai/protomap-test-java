package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryStatutoryReturnBatchAdjuster(double step) implements PrimaryStatutoryReturnBatchModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
