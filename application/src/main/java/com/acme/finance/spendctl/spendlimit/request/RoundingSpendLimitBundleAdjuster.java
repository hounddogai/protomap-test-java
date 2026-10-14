package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitBundleAdjuster(double step) implements SpendLimitBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
