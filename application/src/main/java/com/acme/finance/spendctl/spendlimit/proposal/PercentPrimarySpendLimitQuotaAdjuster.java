package com.acme.finance.spendctl.spendlimit.proposal;

public record PercentPrimarySpendLimitQuotaAdjuster(double percent) implements PrimarySpendLimitQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimarySpendLimitQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
