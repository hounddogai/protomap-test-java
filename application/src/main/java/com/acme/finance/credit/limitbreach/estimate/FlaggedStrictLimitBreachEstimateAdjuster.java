package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictLimitBreachEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictLimitBreachEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
