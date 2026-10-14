package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualRightOfUseRollupAdjuster(double step) implements ManualRightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualRightOfUseRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
