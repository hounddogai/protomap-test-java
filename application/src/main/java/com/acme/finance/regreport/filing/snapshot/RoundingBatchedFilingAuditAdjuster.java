package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedFilingAuditAdjuster(double step) implements BatchedFilingAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedFilingAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
