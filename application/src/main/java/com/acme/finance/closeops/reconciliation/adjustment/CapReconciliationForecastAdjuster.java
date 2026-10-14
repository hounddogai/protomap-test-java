package com.acme.finance.closeops.reconciliation.adjustment;

public record CapReconciliationForecastAdjuster(double cap) implements ReconciliationForecastModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationForecast item, double value) {
        return Math.min(value, cap);
    }
}
