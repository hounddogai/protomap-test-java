package com.acme.finance.closeops.reconciliation.threshold;

public record MinimumReconciliationQuotaAdjuster(double minimum) implements ReconciliationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
