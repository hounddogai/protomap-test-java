package com.acme.finance.revrec.performanceobligation.obligationledger;

public record CapGlobalPerformanceObligationLedgerAdjuster(
        double cap) implements GlobalPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalPerformanceObligationLedger item, double value) {
        return Math.min(value, cap);
    }
}
