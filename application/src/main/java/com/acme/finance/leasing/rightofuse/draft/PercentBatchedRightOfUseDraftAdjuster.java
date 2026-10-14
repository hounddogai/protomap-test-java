package com.acme.finance.leasing.rightofuse.draft;

public record PercentBatchedRightOfUseDraftAdjuster(double percent) implements BatchedRightOfUseDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedRightOfUseDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
