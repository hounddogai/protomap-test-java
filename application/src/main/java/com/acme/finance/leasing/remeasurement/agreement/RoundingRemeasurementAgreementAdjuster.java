package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementAgreementAdjuster(double step) implements RemeasurementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
