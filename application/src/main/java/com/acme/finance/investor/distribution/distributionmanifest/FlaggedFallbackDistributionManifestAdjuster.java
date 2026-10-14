package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackDistributionManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackDistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackDistributionManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
