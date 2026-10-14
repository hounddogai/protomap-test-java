package com.acme.finance.leasing.paymentschedule.manifest;

public record PercentFallbackPaymentScheduleManifestAdjuster(
        double percent) implements FallbackPaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPaymentScheduleManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
