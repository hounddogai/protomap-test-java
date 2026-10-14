package com.acme.finance.credit.creditline.audit;

public record PercentBatchedCreditLineAuditAdjuster(double percent) implements BatchedCreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCreditLineAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
