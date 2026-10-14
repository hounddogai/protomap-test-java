package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledLimitBreachSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledLimitBreachSegmentStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledLimitBreachSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
