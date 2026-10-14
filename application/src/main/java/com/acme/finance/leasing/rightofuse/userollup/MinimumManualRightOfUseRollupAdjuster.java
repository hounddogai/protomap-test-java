package com.acme.finance.leasing.rightofuse.userollup;

public record MinimumManualRightOfUseRollupAdjuster(double minimum) implements ManualRightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualRightOfUseRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
