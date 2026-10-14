package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallWindowAdjuster(double step) implements CapitalCallWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
