package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public record PercentReconciliationPolicyAdjuster(double percent) implements ReconciliationPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
