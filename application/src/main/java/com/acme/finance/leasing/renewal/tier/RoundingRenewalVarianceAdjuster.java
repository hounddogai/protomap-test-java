package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalVarianceAdjuster(double step) implements RenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
