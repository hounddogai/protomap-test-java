package com.acme.finance.leasing.renewal.window;

public record CapRenewalCheckpointAdjuster(double cap) implements RenewalCheckpointModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
