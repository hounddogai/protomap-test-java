package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultSpendLimitClaimAdjuster(double step) implements DefaultSpendLimitClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultSpendLimitClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
