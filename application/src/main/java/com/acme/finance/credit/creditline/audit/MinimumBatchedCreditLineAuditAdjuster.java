package com.acme.finance.credit.creditline.audit;

public record MinimumBatchedCreditLineAuditAdjuster(double minimum) implements BatchedCreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCreditLineAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
