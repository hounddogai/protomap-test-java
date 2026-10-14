package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallVarianceAdjuster(double step) implements CapitalCallVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
