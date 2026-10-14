package com.acme.finance.leasing.paymentschedule.manifest;

public record CapFallbackPaymentScheduleManifestAdjuster(
        double cap) implements FallbackPaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPaymentScheduleManifest item, double value) {
        return Math.min(value, cap);
    }
}
