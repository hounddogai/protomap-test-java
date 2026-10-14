package com.acme.finance.leasing.remeasurement.checkpoint;

public record CapRemeasurementAuditAdjuster(double cap) implements RemeasurementAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementAudit item, double value) {
        return Math.min(value, cap);
    }
}
