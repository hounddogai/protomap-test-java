package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingLeaseRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingLeaseRecordStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingLeaseRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
