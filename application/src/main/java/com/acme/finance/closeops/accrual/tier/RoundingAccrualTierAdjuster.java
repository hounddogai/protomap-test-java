package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualTierAdjuster(double step) implements AccrualTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
