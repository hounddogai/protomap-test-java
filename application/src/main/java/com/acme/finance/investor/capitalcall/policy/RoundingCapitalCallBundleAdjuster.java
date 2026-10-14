package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallBundleAdjuster(double step) implements CapitalCallBundleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
