package com.acme.finance.credit.exposure.claim;

public record PercentExposureClaimAdjuster(double percent) implements ExposureClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
