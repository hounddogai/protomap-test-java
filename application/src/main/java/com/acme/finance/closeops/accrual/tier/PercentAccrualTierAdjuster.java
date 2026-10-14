package com.acme.finance.closeops.accrual.tier;

public record PercentAccrualTierAdjuster(double percent) implements AccrualTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
