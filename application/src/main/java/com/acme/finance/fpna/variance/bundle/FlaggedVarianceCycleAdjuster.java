package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVarianceCycleAdjuster(
        Registry flags,
        String flag,
        double percent) implements VarianceCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VarianceCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
