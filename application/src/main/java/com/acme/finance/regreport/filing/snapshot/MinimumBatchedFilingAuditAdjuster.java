package com.acme.finance.regreport.filing.snapshot;

public record MinimumBatchedFilingAuditAdjuster(double minimum) implements BatchedFilingAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedFilingAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
