package com.acme.finance.revrec.schedule.globalschedulebatch;

public record CapPrimaryScheduleBatchAdjuster(double cap) implements PrimaryScheduleBatchModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryScheduleBatch item, double value) {
        return Math.min(value, cap);
    }
}
