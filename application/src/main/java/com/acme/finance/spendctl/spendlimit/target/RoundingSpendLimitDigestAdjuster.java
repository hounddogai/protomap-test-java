package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitDigestAdjuster(double step) implements SpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
