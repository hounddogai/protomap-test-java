package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledRenewalAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledRenewalAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledRenewalAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
