package com.acme.finance.spendctl.spendlimit.agreement;

public record PercentSpendLimitManifestAdjuster(double percent) implements SpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
