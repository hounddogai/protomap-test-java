package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedExposureBundleAdjuster(double step) implements BatchedExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedExposureBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
