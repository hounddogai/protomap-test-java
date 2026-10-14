package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPeriodCloseThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements PeriodCloseThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PeriodCloseThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
