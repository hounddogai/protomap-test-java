package com.acme.finance.leasing.rightofuse.usetier;

public record CapPrimaryRightOfUseTierAdjuster(double cap) implements PrimaryRightOfUseTierStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryRightOfUseTier item, double value) {
        return Math.min(value, cap);
    }
}
