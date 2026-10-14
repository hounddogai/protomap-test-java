package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNavThresholdAdjuster(Registry flags, String flag, double percent) implements NavThresholdStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NavThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
