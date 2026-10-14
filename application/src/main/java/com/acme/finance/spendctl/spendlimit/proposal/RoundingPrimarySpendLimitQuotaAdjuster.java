package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimarySpendLimitQuotaAdjuster(double step) implements PrimarySpendLimitQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimarySpendLimitQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
