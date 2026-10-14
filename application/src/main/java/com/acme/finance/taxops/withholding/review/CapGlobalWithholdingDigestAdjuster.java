package com.acme.finance.taxops.withholding.review;

public record CapGlobalWithholdingDigestAdjuster(double cap) implements GlobalWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalWithholdingDigest item, double value) {
        return Math.min(value, cap);
    }
}
