package com.acme.finance.taxops.nexus.entry;

public record RollingNexusEntryBookingDateOffsetAdjuster(double weight) implements RollingNexusEntryStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(RollingNexusEntry item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
