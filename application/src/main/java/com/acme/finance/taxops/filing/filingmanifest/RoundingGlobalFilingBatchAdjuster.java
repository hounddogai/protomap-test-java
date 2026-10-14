package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalFilingBatchAdjuster(double step) implements GlobalFilingBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalFilingBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
