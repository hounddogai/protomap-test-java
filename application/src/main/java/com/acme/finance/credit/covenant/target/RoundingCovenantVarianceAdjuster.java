package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantVarianceAdjuster(double step) implements CovenantVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
