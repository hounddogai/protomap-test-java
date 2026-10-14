package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseVarianceAdjuster(double step) implements RightOfUseVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
