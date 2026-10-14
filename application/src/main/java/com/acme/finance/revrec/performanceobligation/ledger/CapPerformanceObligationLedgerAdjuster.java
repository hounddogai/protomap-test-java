package com.acme.finance.revrec.performanceobligation.ledger;

public record CapPerformanceObligationLedgerAdjuster(double cap) implements PerformanceObligationLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationLedger item, double value) {
        return Math.min(value, cap);
    }
}
