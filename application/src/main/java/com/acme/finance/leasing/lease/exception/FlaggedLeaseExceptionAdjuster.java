package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLeaseExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements LeaseExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LeaseException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
