package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingBatchAdjuster(double step) implements FilingBatchStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
