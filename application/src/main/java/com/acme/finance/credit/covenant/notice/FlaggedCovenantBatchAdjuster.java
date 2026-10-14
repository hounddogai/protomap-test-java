package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCovenantBatchAdjuster(Registry flags, String flag, double percent) implements CovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CovenantBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
