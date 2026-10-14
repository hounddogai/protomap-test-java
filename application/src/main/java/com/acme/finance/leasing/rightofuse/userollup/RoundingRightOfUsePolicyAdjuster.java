package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUsePolicyAdjuster(double step) implements RightOfUsePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUsePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
