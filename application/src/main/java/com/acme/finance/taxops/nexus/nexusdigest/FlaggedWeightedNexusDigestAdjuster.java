package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedNexusDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedNexusDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedNexusDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
