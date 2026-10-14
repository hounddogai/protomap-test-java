package com.acme.finance.closeops.consolidation.bundle;

public record CapConsolidationBundleAdjuster(double cap) implements ConsolidationBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationBundle item, double value) {
        return Math.min(value, cap);
    }
}
