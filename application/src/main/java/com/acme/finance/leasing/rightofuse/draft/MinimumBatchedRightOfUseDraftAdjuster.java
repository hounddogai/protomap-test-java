package com.acme.finance.leasing.rightofuse.draft;

public record MinimumBatchedRightOfUseDraftAdjuster(double minimum) implements BatchedRightOfUseDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedRightOfUseDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
