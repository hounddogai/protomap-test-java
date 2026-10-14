package com.acme.finance.spendctl.spendlimit.limitrule;

public record MinimumBatchedSpendLimitSlotAdjuster(double minimum) implements BatchedSpendLimitSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedSpendLimitSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
