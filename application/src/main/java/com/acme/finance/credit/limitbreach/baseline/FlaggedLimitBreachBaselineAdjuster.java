package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
