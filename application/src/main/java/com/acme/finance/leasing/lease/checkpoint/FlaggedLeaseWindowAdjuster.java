package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLeaseWindowAdjuster(Registry flags, String flag, double percent) implements LeaseWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LeaseWindow item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
