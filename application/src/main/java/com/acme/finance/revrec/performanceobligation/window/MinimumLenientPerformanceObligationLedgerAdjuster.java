package com.acme.finance.revrec.performanceobligation.window;

public record MinimumLenientPerformanceObligationLedgerAdjuster(
        double minimum) implements LenientPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientPerformanceObligationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
