package com.acme.finance.revrec.performanceobligation.ledger;

public record PerformanceObligationLedgerQuantityOffsetAdjuster(
        double weight) implements PerformanceObligationLedgerFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationLedger item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
