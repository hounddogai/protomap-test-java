package com.acme.finance.closeops.reconciliation.threshold;

public record PercentReconciliationQuotaAdjuster(double percent) implements ReconciliationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
