package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingPerformanceObligationThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingPerformanceObligationThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingPerformanceObligationThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
