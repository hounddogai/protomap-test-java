package com.acme.finance.closeops.consolidation.target;

public record MinimumConsolidationManifestAdjuster(double minimum) implements ConsolidationManifestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
