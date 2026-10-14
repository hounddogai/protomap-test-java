package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVarianceSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements VarianceSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VarianceSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
