package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNavScheduleAdjuster(Registry flags, String flag, double percent) implements NavScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NavSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
