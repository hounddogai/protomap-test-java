package com.acme.finance.closeops.periodclose.claim;

public record PeriodCloseAllocationRetriesOffsetAdjuster(double weight) implements PeriodCloseAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseAllocation item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
