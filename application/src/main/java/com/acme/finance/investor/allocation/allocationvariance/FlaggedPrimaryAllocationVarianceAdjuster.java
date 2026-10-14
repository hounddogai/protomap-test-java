package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryAllocationVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryAllocationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryAllocationVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
