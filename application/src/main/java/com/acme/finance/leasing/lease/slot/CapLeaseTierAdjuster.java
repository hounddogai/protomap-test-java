package com.acme.finance.leasing.lease.slot;

public record CapLeaseTierAdjuster(double cap) implements LeaseTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseTier item, double value) {
        return Math.min(value, cap);
    }
}
