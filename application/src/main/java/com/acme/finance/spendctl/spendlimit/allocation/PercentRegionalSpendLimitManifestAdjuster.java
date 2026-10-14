package com.acme.finance.spendctl.spendlimit.allocation;

public record PercentRegionalSpendLimitManifestAdjuster(double percent) implements RegionalSpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalSpendLimitManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
