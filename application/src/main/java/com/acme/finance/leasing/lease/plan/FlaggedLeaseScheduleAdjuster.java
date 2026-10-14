package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLeaseScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements LeaseScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LeaseSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
