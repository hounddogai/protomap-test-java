package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalDistributionSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalDistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalDistributionSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
