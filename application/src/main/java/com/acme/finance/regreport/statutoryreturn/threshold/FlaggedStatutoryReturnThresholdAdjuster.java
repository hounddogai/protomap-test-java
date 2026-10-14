package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStatutoryReturnThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements StatutoryReturnThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StatutoryReturnThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
