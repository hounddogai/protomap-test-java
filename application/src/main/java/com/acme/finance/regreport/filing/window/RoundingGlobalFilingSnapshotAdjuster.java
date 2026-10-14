package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalFilingSnapshotAdjuster(double step) implements GlobalFilingSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalFilingSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
