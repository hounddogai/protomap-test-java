package com.acme.finance.taxops.filing.allocation;

public record CappedFilingAllocationAttemptsOffsetAdjuster(double weight) implements CappedFilingAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(CappedFilingAllocation item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
