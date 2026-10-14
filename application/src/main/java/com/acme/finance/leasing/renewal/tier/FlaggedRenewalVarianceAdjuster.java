package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements RenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
