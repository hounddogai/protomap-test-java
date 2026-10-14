package com.acme.finance.investor.fund.tier;

public record PercentFundManifestAdjuster(double percent) implements FundManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
