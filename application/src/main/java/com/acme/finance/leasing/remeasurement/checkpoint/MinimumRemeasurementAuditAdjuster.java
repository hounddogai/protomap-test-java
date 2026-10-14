package com.acme.finance.leasing.remeasurement.checkpoint;

public record MinimumRemeasurementAuditAdjuster(double minimum) implements RemeasurementAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
