package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalSweepBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalSweepBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalSweepBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
