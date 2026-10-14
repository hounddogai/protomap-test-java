package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record PercentGlobalReconciliationCycleAdjuster(double percent) implements GlobalReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalReconciliationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
