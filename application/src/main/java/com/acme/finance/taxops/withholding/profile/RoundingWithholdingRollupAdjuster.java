package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingRollupAdjuster(double step) implements WithholdingRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
