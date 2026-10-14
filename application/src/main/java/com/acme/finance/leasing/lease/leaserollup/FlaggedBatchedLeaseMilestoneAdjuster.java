package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedLeaseMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedLeaseMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedLeaseMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
