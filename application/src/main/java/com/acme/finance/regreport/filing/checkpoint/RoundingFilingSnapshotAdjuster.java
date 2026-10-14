package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingSnapshotAdjuster(double step) implements FilingSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
