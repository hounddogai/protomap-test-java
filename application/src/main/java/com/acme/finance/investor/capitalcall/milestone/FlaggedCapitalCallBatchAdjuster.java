package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCapitalCallBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements CapitalCallBatchFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CapitalCallBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
