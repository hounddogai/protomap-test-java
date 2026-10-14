package com.acme.finance.leasing.paymentschedule.request;

public record PaymentScheduleManifestMinimumOffsetAdjuster(double weight) implements PaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleManifest item, double value) {
        return value + item.getMinimum() * weight;
    }
}
