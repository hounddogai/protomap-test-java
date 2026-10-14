package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record PercentStrictReconciliationWindowAdjuster(double percent) implements StrictReconciliationWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictReconciliationWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
