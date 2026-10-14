package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingBundleAdjuster(double step) implements WithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
