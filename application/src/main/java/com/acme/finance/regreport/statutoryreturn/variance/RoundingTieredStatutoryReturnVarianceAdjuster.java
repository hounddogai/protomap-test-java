package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredStatutoryReturnVarianceAdjuster(double step) implements TieredStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredStatutoryReturnVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
