package com.acme.finance.closeops.reconciliation.bundle;

public record PercentFallbackReconciliationCycleAdjuster(
        double percent) implements FallbackReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackReconciliationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
