package com.acme.finance.closeops.consolidation.target;

public record CapConsolidationManifestAdjuster(double cap) implements ConsolidationManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationManifest item, double value) {
        return Math.min(value, cap);
    }
}
