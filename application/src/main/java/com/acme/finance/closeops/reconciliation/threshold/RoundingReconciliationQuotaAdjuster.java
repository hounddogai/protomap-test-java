package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationQuotaAdjuster(double step) implements ReconciliationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
