package com.acme.finance.taxops.nexus.target;

public record ManualNexusWindowGraceDaysOffsetAdjuster(double weight) implements ManualNexusWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ManualNexusWindow item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
