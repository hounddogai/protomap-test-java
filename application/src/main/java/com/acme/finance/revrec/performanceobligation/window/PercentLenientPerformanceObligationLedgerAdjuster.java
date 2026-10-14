package com.acme.finance.revrec.performanceobligation.window;

public record PercentLenientPerformanceObligationLedgerAdjuster(
        double percent) implements LenientPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientPerformanceObligationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
