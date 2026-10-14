package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientRenewalVarianceAdjuster(double step) implements LenientRenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientRenewalVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
