package com.acme.finance.closeops.periodclose.summary;

public record PercentCappedPeriodCloseAuditAdjuster(double percent) implements CappedPeriodCloseAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedPeriodCloseAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
