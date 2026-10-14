package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDeferralThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements DeferralThresholdStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DeferralThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
