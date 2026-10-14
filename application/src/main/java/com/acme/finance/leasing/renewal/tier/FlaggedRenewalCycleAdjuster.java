package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalCycleAdjuster(Registry flags, String flag, double percent) implements RenewalCycleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
