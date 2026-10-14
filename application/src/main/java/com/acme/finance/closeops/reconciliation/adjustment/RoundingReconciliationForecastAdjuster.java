package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationForecastAdjuster(double step) implements ReconciliationForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
