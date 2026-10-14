package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseBundleAdjuster(double step) implements RightOfUseBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
