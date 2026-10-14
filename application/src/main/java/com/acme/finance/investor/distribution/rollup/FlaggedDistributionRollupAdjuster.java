package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDistributionRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements DistributionRollupFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DistributionRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
