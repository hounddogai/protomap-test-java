package com.acme.finance.taxops.withholding.template;

public record PercentFallbackWithholdingDigestAdjuster(double percent) implements FallbackWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackWithholdingDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
