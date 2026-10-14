package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackSpendLimitDigestAdjuster(double step) implements FallbackSpendLimitDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackSpendLimitDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
