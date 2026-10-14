package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualFilingWindowAdjuster(double step) implements ManualFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualFilingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
