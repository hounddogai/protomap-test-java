package com.acme.finance.leasing.paymentschedule.manifest;

public record CapBatchedPaymentScheduleManifestAdjuster(double cap) implements BatchedPaymentScheduleManifestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPaymentScheduleManifest item, double value) {
        return Math.min(value, cap);
    }
}
