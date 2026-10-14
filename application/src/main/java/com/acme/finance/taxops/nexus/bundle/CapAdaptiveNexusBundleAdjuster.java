package com.acme.finance.taxops.nexus.bundle;

public record CapAdaptiveNexusBundleAdjuster(double cap) implements AdaptiveNexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveNexusBundle item, double value) {
        return Math.min(value, cap);
    }
}
