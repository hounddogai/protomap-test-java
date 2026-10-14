package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledAccrualDigestAdjuster(double step) implements ScheduledAccrualDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledAccrualDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
