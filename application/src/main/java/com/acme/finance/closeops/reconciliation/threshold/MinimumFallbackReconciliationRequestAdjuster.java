package com.acme.finance.closeops.reconciliation.threshold;

public record MinimumFallbackReconciliationRequestAdjuster(
        double minimum) implements FallbackReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackReconciliationRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
