package com.acme.finance.closeops.periodclose.variance;

public record CapTieredPeriodCloseAuditAdjuster(double cap) implements TieredPeriodCloseAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPeriodCloseAudit item, double value) {
        return Math.min(value, cap);
    }
}
