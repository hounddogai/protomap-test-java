package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingStatutoryReturnSummaryAdjuster(
        double step) implements RollingStatutoryReturnSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingStatutoryReturnSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
