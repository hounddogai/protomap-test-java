package com.acme.finance.closeops.elimination.threshold;

public record PercentFallbackEliminationManifestAdjuster(
        double percent) implements FallbackEliminationManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackEliminationManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
