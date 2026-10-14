package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseRequestAdjuster(double step) implements RightOfUseRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
