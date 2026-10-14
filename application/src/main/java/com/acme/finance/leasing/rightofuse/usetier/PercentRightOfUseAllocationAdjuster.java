package com.acme.finance.leasing.rightofuse.usetier;

public record PercentRightOfUseAllocationAdjuster(double percent) implements RightOfUseAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
