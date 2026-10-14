package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedWithholdingBundleAdjuster(double step) implements WeightedWithholdingBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedWithholdingBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
