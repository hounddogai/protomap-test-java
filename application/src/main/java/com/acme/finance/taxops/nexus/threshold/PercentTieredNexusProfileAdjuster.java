package com.acme.finance.taxops.nexus.threshold;

public record PercentTieredNexusProfileAdjuster(double percent) implements TieredNexusProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredNexusProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
