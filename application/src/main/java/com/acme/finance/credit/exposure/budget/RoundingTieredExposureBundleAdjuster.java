package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredExposureBundleAdjuster(double step) implements TieredExposureBundleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredExposureBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
