package com.acme.finance.credit.exposure.exposuresnapshot;

public record MinimumPendingExposureTargetAdjuster(double minimum) implements PendingExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingExposureTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
