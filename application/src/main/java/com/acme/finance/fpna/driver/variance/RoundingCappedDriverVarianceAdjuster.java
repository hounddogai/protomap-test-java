package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedDriverVarianceAdjuster(double step) implements CappedDriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedDriverVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
