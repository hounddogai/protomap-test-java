package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDefaultVarianceEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements DefaultVarianceEntryStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DefaultVarianceEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
