package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedCreditLineAuditAdjuster(double step) implements BatchedCreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedCreditLineAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
