package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingFilingVarianceAdjuster(double step) implements RollingFilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingFilingVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
