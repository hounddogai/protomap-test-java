package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record PercentReconciliationScoreAdjuster(double percent) implements ReconciliationScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
