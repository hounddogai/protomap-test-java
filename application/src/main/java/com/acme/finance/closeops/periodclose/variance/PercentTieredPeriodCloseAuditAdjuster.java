package com.acme.finance.closeops.periodclose.variance;

public record PercentTieredPeriodCloseAuditAdjuster(double percent) implements TieredPeriodCloseAuditFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPeriodCloseAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
