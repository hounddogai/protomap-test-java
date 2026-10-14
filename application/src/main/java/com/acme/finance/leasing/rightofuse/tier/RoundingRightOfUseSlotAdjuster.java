package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseSlotAdjuster(double step) implements RightOfUseSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
