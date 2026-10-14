package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallTargetAdjuster(double step) implements CapitalCallTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
