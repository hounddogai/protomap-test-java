package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedNavGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedNavGroupFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedNavGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
