package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimarySweepTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimarySweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimarySweepTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
