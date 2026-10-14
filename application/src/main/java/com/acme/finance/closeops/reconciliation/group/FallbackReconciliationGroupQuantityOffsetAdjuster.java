package com.acme.finance.closeops.reconciliation.group;

public record FallbackReconciliationGroupQuantityOffsetAdjuster(
        double weight) implements FallbackReconciliationGroupStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(FallbackReconciliationGroup item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
