package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDistributionTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements DistributionTierStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DistributionTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
