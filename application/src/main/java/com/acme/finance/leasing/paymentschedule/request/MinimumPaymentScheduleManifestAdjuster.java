package com.acme.finance.leasing.paymentschedule.request;

public record MinimumPaymentScheduleManifestAdjuster(double minimum) implements PaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
