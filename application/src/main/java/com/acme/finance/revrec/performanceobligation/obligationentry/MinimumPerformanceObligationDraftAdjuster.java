package com.acme.finance.revrec.performanceobligation.obligationentry;

public record MinimumPerformanceObligationDraftAdjuster(double minimum) implements PerformanceObligationDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
