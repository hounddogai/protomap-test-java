package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryAllocationExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryAllocationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryAllocationException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
