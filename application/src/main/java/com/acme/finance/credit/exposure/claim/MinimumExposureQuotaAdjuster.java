package com.acme.finance.credit.exposure.claim;

public record MinimumExposureQuotaAdjuster(double minimum) implements ExposureQuotaModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
