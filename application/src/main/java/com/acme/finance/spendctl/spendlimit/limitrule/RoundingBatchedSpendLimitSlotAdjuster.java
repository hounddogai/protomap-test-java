package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedSpendLimitSlotAdjuster(double step) implements BatchedSpendLimitSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedSpendLimitSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
