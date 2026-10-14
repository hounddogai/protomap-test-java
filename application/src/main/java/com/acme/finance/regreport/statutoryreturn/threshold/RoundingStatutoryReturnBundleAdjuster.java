package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnBundleAdjuster(double step) implements StatutoryReturnBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
