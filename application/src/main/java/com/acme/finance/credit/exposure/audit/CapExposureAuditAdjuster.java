package com.acme.finance.credit.exposure.audit;

public record CapExposureAuditAdjuster(double cap) implements ExposureAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureAudit item, double value) {
        return Math.min(value, cap);
    }
}
