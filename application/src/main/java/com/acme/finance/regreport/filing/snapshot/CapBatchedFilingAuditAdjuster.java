package com.acme.finance.regreport.filing.snapshot;

public record CapBatchedFilingAuditAdjuster(double cap) implements BatchedFilingAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedFilingAudit item, double value) {
        return Math.min(value, cap);
    }
}
