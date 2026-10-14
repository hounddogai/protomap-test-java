package com.acme.finance.taxops.withholding.review;

public record PercentGlobalWithholdingDigestAdjuster(double percent) implements GlobalWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalWithholdingDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
