package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalScheduleItemAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalScheduleItemStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalScheduleItem item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
