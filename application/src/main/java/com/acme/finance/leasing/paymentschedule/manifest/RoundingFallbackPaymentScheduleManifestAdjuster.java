package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPaymentScheduleManifestAdjuster(
        double step) implements FallbackPaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPaymentScheduleManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
