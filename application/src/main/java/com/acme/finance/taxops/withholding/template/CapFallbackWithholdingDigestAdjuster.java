package com.acme.finance.taxops.withholding.template;

public record CapFallbackWithholdingDigestAdjuster(double cap) implements FallbackWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackWithholdingDigest item, double value) {
        return Math.min(value, cap);
    }
}
