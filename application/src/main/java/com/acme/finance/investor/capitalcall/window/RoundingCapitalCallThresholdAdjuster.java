package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallThresholdAdjuster(double step) implements CapitalCallThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
