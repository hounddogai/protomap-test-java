package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualEstimateAdjuster(double step) implements AccrualEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
