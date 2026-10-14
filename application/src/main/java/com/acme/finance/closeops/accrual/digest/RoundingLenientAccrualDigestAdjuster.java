package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientAccrualDigestAdjuster(double step) implements LenientAccrualDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientAccrualDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
