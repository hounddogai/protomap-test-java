package com.acme.finance.closeops.accrual.manifest;

public record PercentWeightedAccrualAuditAdjuster(double percent) implements WeightedAccrualAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedAccrualAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
