package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVarianceRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements VarianceRequestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VarianceRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
