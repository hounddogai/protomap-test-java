package com.acme.finance.closeops.elimination.slot;

public record StrictEliminationTargetGraceDaysOffsetAdjuster(double weight) implements StrictEliminationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(StrictEliminationTarget item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
