package com.acme.finance.regreport.filing.audit;

public record CapFilingAuditAdjuster(double cap) implements FilingAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingAudit item, double value) {
        return Math.min(value, cap);
    }
}
