package com.acme.finance.leasing.paymentschedule.manifest;

public record FallbackPaymentScheduleManifestPrincipalOffsetAdjuster(
        double weight) implements FallbackPaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(FallbackPaymentScheduleManifest item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
