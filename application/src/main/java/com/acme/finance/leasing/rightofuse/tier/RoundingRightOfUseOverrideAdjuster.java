package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseOverrideAdjuster(double step) implements RightOfUseOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
