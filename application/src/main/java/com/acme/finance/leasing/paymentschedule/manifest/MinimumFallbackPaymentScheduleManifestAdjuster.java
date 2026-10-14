package com.acme.finance.leasing.paymentschedule.manifest;

public record MinimumFallbackPaymentScheduleManifestAdjuster(
        double minimum) implements FallbackPaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPaymentScheduleManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
