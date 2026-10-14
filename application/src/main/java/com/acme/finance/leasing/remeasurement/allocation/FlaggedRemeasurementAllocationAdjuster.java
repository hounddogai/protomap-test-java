package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRemeasurementAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements RemeasurementAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RemeasurementAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
