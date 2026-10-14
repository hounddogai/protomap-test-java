package com.acme.finance.fpna.allocation.checkpoint;

public record DefaultAllocationLedgerCreatedAtOffsetAdjuster(double weight) implements DefaultAllocationLedgerStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(DefaultAllocationLedger item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
