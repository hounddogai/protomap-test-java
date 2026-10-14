package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledFilingNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledFilingNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledFilingNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
