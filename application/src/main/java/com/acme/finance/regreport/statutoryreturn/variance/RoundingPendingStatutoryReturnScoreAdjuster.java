package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingStatutoryReturnScoreAdjuster(double step) implements PendingStatutoryReturnScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingStatutoryReturnScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
