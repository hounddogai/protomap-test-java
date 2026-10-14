package com.acme.finance.leasing.rightofuse.preference;

public record ScheduledRightOfUseAllocationAttemptsOffsetAdjuster(
        double weight) implements ScheduledRightOfUseAllocationStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(ScheduledRightOfUseAllocation item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
