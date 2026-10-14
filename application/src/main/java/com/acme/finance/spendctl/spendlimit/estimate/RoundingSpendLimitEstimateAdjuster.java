package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitEstimateAdjuster(double step) implements SpendLimitEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
