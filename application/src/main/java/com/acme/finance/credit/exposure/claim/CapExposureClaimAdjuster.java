package com.acme.finance.credit.exposure.claim;

public record CapExposureClaimAdjuster(double cap) implements ExposureClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureClaim item, double value) {
        return Math.min(value, cap);
    }
}
