package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledFundVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledFundVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledFundVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
