package com.acme.finance.taxops.nexus.nexusestimate;

public record NexusBundleBookingDateOffsetAdjuster(double weight) implements NexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(NexusBundle item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
