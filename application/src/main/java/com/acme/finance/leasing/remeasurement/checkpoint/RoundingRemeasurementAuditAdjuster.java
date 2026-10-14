package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementAuditAdjuster(double step) implements RemeasurementAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
