package com.acme.finance.revrec.performanceobligation.ledger;

public record MinimumPerformanceObligationLedgerAdjuster(double minimum) implements PerformanceObligationLedgerFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
