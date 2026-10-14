package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimarySpendLimitDigestAdjuster(double step) implements PrimarySpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimarySpendLimitDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
