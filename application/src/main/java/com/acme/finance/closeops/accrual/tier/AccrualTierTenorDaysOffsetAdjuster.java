package com.acme.finance.closeops.accrual.tier;

public record AccrualTierTenorDaysOffsetAdjuster(double weight) implements AccrualTierFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(AccrualTier item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
