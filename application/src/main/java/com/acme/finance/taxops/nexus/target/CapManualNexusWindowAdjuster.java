package com.acme.finance.taxops.nexus.target;

public record CapManualNexusWindowAdjuster(double cap) implements ManualNexusWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualNexusWindow item, double value) {
        return Math.min(value, cap);
    }
}
