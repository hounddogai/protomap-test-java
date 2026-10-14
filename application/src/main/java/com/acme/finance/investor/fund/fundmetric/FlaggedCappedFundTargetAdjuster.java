package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedFundTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedFundTargetFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedFundTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
