package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
