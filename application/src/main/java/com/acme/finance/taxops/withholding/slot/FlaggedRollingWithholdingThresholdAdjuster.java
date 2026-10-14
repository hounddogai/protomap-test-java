package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingWithholdingThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingWithholdingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingWithholdingThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
