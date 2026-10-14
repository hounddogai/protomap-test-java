package com.acme.finance.closeops.reconciliation.threshold;

public record PercentFallbackReconciliationRequestAdjuster(
        double percent) implements FallbackReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackReconciliationRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
