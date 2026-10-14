package com.acme.finance.leasing.rightofuse.checkpoint;

public record PercentPendingRightOfUseAllocationAdjuster(
        double percent) implements PendingRightOfUseAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingRightOfUseAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
