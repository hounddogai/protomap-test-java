package com.acme.finance.closeops.accrual.assignment;

public record RollingAccrualClaimFxRateOffsetAdjuster(double weight) implements RollingAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RollingAccrualClaim item, double value) {
        return value + item.getFxRate() * weight;
    }
}
