package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSweepTierAdjuster(Registry flags, String flag, double percent) implements SweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SweepTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
