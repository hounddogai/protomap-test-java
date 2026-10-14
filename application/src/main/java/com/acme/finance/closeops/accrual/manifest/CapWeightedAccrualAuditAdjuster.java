package com.acme.finance.closeops.accrual.manifest;

public record CapWeightedAccrualAuditAdjuster(double cap) implements WeightedAccrualAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedAccrualAudit item, double value) {
        return Math.min(value, cap);
    }
}
