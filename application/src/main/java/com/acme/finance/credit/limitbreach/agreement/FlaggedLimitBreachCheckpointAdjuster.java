package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
