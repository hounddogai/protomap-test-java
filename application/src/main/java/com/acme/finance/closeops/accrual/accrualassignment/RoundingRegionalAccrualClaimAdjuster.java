package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAccrualClaimAdjuster(double step) implements RegionalAccrualClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAccrualClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
