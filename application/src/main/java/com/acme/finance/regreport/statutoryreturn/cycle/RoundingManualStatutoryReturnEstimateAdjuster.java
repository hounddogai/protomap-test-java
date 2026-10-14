package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualStatutoryReturnEstimateAdjuster(
        double step) implements ManualStatutoryReturnEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualStatutoryReturnEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
