package com.acme.finance.credit.covenant.template;

public record ScheduledCovenantEntryPriorityOffsetAdjuster(double weight) implements ScheduledCovenantEntryFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(ScheduledCovenantEntry item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
