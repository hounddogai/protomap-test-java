package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackLimitBreachCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackLimitBreachCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackLimitBreachCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
