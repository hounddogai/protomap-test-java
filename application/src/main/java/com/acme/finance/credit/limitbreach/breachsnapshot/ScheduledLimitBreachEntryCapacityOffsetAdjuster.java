package com.acme.finance.credit.limitbreach.breachsnapshot;

public record ScheduledLimitBreachEntryCapacityOffsetAdjuster(
        double weight) implements ScheduledLimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ScheduledLimitBreachEntry item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
