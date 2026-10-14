package com.acme.finance.closeops.reconciliation.adjustment;

public record PercentReconciliationForecastAdjuster(double percent) implements ReconciliationForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
