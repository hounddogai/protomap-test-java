package com.acme.finance.spendctl.spendlimit.allocation;

public record SpendLimitAllocationPriorityOffsetAdjuster(double weight) implements SpendLimitAllocationFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(SpendLimitAllocation item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
