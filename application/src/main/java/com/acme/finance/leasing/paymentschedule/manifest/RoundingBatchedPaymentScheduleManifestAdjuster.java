package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPaymentScheduleManifestAdjuster(
        double step) implements BatchedPaymentScheduleManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPaymentScheduleManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
