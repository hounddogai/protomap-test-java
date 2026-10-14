package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedStatutoryReturnVarianceAdjuster(double step) implements CappedStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedStatutoryReturnVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
