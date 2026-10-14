package com.acme.finance.closeops.elimination.threshold;

public record MinimumFallbackEliminationManifestAdjuster(
        double minimum) implements FallbackEliminationManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackEliminationManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
