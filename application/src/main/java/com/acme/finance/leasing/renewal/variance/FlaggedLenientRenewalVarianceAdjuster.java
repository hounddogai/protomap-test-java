package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientRenewalVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientRenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientRenewalVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
