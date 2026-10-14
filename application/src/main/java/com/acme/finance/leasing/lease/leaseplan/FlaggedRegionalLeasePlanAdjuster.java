package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalLeasePlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalLeasePlanStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalLeasePlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
