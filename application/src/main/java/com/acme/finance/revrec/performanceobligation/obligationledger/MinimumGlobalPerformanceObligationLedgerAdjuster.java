package com.acme.finance.revrec.performanceobligation.obligationledger;

public record MinimumGlobalPerformanceObligationLedgerAdjuster(
        double minimum) implements GlobalPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalPerformanceObligationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
