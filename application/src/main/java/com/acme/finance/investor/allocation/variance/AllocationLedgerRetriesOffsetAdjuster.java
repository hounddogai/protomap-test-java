package com.acme.finance.investor.allocation.variance;

public record AllocationLedgerRetriesOffsetAdjuster(double weight) implements AllocationLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
