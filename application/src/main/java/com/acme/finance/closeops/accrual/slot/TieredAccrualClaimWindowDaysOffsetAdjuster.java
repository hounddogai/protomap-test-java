package com.acme.finance.closeops.accrual.slot;

public record TieredAccrualClaimWindowDaysOffsetAdjuster(double weight) implements TieredAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(TieredAccrualClaim item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
