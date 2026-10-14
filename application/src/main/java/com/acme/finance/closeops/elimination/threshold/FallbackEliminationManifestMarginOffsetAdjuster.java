package com.acme.finance.closeops.elimination.threshold;

public record FallbackEliminationManifestMarginOffsetAdjuster(
        double weight) implements FallbackEliminationManifestModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(FallbackEliminationManifest item, double value) {
        return value + item.getMargin() * weight;
    }
}
