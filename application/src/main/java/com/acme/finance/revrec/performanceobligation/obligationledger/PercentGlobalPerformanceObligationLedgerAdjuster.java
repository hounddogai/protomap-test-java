package com.acme.finance.revrec.performanceobligation.obligationledger;

public record PercentGlobalPerformanceObligationLedgerAdjuster(
        double percent) implements GlobalPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPerformanceObligationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
