package com.acme.finance.revrec.performanceobligation.adjustment;

public record CapPerformanceObligationAuditAdjuster(double cap) implements PerformanceObligationAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationAudit item, double value) {
        return Math.min(value, cap);
    }
}
