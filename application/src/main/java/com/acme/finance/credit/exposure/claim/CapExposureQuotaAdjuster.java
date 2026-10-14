package com.acme.finance.credit.exposure.claim;

public record CapExposureQuotaAdjuster(double cap) implements ExposureQuotaModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureQuota item, double value) {
        return Math.min(value, cap);
    }
}
