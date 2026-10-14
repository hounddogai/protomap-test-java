package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementQuotaAdjuster(double step) implements RemeasurementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
