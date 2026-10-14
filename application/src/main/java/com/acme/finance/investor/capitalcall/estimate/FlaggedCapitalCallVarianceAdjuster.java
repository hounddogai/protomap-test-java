package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCapitalCallVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements CapitalCallVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CapitalCallVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
