package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnEstimateAdjuster(double step) implements StatutoryReturnEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
