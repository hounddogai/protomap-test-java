package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public record CapPrimarySweepTierAdjuster(double cap) implements PrimarySweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimarySweepTier item, double value) {
        return Math.min(value, cap);
    }
}
