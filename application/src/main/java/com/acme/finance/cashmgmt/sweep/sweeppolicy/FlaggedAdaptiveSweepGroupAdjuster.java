package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveSweepGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveSweepGroupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveSweepGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
